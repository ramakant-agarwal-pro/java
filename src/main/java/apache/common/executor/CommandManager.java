package apache.common.executor;

import org.apache.commons.exec.*;

import java.util.concurrent.*;

public class CommandManager {

    private final ExecutorService executorService;
    private final int timeoutInMillis;

    public CommandManager(int maxConcurrentCommands, int timeoutInMillis) {
        this.executorService = Executors.newFixedThreadPool(maxConcurrentCommands);
        this.timeoutInMillis = timeoutInMillis;
    }

    public void submitCommand(CommandLine command) {
        executorService.submit(() -> {
            DefaultExecutor executor = new DefaultExecutor();
            ExecuteWatchdog watchdog = new ExecuteWatchdog(timeoutInMillis);
            executor.setWatchdog(watchdog);
            DefaultExecuteResultHandler defaultExecuteResultHandler = new DefaultExecuteResultHandler();

            try {
                System.out.println("Thread : " + Thread.currentThread().getName() + "  Executing command: " + command.toString());
                executor.execute(command,defaultExecuteResultHandler);  // Command executed asynchronously
                defaultExecuteResultHandler.waitFor(10);
                try {
                    System.out.println("Thread : " + Thread.currentThread().getName() +" trying to find exit status for " +command);
                    int exitValue = defaultExecuteResultHandler.getExitValue();
                    System.out.println("Thread : " + Thread.currentThread().getName() +"  Executing command: " + command.toString() + " returned with " + exitValue);
                } catch (Exception e) {
                    System.out.println("Thread : " + Thread.currentThread().getName() + " At run time exception for command " +  command.toString());
                   // watchdog.destroyProcess();
                    e.printStackTrace();
                }

            } catch (ExecuteException e) {
                if (watchdog.killedProcess()) {
                    System.out.println("Command was killed due to timeout.");
                } else {
                    System.out.println("Command execution failed: " + e.getMessage());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public void shutdown() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
        }
    }

    public static void main(String[] args) {
        CommandManager commandManager = new CommandManager(2, 2*60*1000); // Limit to 5 concurrent commands, 2-minute timeout

        // Example commands
        CommandLine command1 = new CommandLine("sleep").addArgument("2"); // Example command
        CommandLine command2 = new CommandLine("echo").addArgument("Hello, World!");
        CommandLine command3 = new CommandLine("/Users/ramakantagarwal/Downloads/personal/learning/tempDir/shellScript/testScript.sh");

        // Submit commands
        commandManager.submitCommand(command1);
        /*for(int i=0;i<3;i++) {
            CommandLine command = new CommandLine("echo").addArgument("Hello, World!" + i);
            commandManager.submitCommand(command);
        }*/
        commandManager.submitCommand(command2);
        commandManager.submitCommand(command3);

        // Graceful shutdown after commands
        commandManager.shutdown();
    }
}
