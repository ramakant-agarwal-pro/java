package org.example;

import java.io.IOException;
import java.lang.Process;
import java.util.ArrayList;
import java.util.List;

public class MainProgPID {
    private static List<Process> childProcesses = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        // Register shutdown hook
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Shutting down...");
            for (Process process : childProcesses) {
                System.out.println("Destroying process: " + process.pid());
                process.destroy();  // Gracefully stop the process
                // Use process.destroyForcibly() if you want to force kill the process
            }
        }));

        // Create a sample child process
        ProcessBuilder pb = new ProcessBuilder("ping", "-n", "10", "localhost");
        Process process = pb.start();
        childProcesses.add(process);

        // Simulate main program running
        try {
            Thread.sleep(5000);  // Main program runs for 5 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Main program finished.");
    }
}
