package apache.common.executor;

public class FindChildForParentPID {
    public static void main(String[] args) {
        String processName = "apache.common.executor.MainProgram";

        /*ProcessHandle.allProcesses().forEach(process->
            System.out.println("Command: " + process.info().command() +
                    " toString " + process.info().toString()
                    + " pid:" + process.pid())
        );
*/
        ProcessHandle.allProcesses().forEach(process -> {
            if (process.info().toString().contains("apache.common.executor.MainProgram")) {
                System.out.println("MainProgram has pid " + process.pid());
                System.out.println("alternate Command: " + process.info().commandLine() +
                        " args " + process.info().arguments()
                        + " pid:" + process.pid());

                ProcessHandle.of(process.pid()).ifPresent(parentProcess -> {
                    parentProcess.children().forEach(child -> System.out.println("parent pid " + process.pid() + " child pid :" + child.pid()));
                });
            }
        });
        /*ProcessHandle.allProcesses()
                .filter(process -> process.info().command().isPresent())
                .filter(process -> process.info().command().get().contains(processName))
                .forEach(process -> {
                    Optional<String> cmd = process.info().command();
                    System.out.println("Process Name: " + cmd.orElse("Unknown"));
                    System.out.println("PID: " + process.pid());
                });*/
    }
}
