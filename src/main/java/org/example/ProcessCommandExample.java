package org.example;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ProcessCommandExample {
    public static void main(String[] args) {
        try {
            // Create a ProcessBuilder to run the "ps -ef" command
            ProcessBuilder processBuilder = new ProcessBuilder("ps -ef | grep " + 501);
            processBuilder = new ProcessBuilder("bash", "-c","ps -ef | grep '^" + 501 + "'");
            // Start the process
            Process process = processBuilder.start();

            // Capture the output of the command
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            int totalRecords  = 0;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                totalRecords ++;
            }

            // Wait for the process to finish and get the exit code
            int exitCode = process.waitFor();
            System.out.println("\nExited with code: " + exitCode);
            System.out.println("ProcessCommandExample.main" +  totalRecords);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

