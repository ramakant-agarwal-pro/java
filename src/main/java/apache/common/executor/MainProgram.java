package apache.common.executor;

import org.apache.commons.exec.CommandLine;
import org.apache.commons.exec.DefaultExecuteResultHandler;
import org.apache.commons.exec.DefaultExecutor;
import org.apache.commons.exec.ExecuteWatchdog;

import javax.swing.*;
import java.io.IOException;
import java.time.Instant;
import java.util.Date;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

public class MainProgram {
    public static void main(String[] args) {

        invokeSomeCode();
        System.exit(1);
        ProcessHandle processHandle = ProcessHandle.current();
        System.out.println(Thread.currentThread().getName() + " pid is " + processHandle.pid());
        // Command to invoke another Java program
        String javaHome = System.getProperty("java.home");
        javaHome = "/usr";
        String javaBin = javaHome + "/bin/java";
        String classpath = System.getProperty("java.class.path");
        String className = "apache.common.executor.InvokedProgram"; // The name of the second program (InvokedProgram.java)

        // Build the command to execute the second Java program
        CommandLine commandLine = new CommandLine(javaBin);
        commandLine.addArgument("-cp");
        commandLine.addArgument(classpath);
        commandLine.addArgument(className);

        DefaultExecutor executor = new DefaultExecutor();
        ExecuteWatchdog watchdog = new ExecuteWatchdog(TimeUnit.SECONDS.toMillis(10000)); // 10 seconds timeout
        executor.setWatchdog(watchdog);
        DefaultExecuteResultHandler defaultExecuteResultHandler = new DefaultExecuteResultHandler();

        // Attach a shutdown hook to ensure process is killed if the main program is terminated
        /*Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (watchdog != null && watchdog.isWatching()) {
                watchdog.destroyProcess(); // Kill the process if the main program is killed
                System.out.println("Shutdown hook: Invoked process terminated.");
            }
        }));*/


        try {
            System.out.println("Starting InvokedProgram... with commandLine " + commandLine );
            executor.execute(commandLine,defaultExecuteResultHandler);
            defaultExecuteResultHandler.waitFor();
        } catch (IOException e) {
            System.err.println("Failed to execute InvokedProgram: " + e.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("back to main");
    }

    private static void invokeSomeCode() {
        Optional<ProcessHandle> processHandle = ProcessHandle.of(2239);
        Instant instant = processHandle.get().info().startInstant().get();
        System.out.println("In MS  " + instant.getEpochSecond() + " and " + instant.toEpochMilli());
        System.out.println("In date " + new Date(instant.getEpochSecond()) + " and " + new Date(instant.toEpochMilli()));
    }
}
