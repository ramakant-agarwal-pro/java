package org.example;

public class MemoryUsage {

    public static void main(String[] args) {
        // Get the Java runtime
        Runtime runtime = Runtime.getRuntime();

        // Run the garbage collector before taking memory measurements
        runtime.gc();

        // Memory usage before the program
        long beforeUsedMemory = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Memory used before the program: " + bytesToMB(beforeUsedMemory) + " MB");

        // Run your program logic
        runProgram();

        // Run garbage collection again to get more accurate results
        runtime.gc();

        // Memory usage after the program
        long afterUsedMemory = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Memory used after the program: " + bytesToMB(afterUsedMemory) + " MB");

        // Memory difference
        long memoryDifference = afterUsedMemory - beforeUsedMemory;
        System.out.println("Memory difference: " + bytesToMB(memoryDifference) + " MB");
    }

    // Example program logic (you can replace this with your actual logic)
    private static void runProgram() {
        int[] largeArray = new int[10_000_000]; // Simulate memory usage
        for (int i = 0; i < largeArray.length; i++) {
            largeArray[i] = i;
        }
    }

    // Utility method to convert bytes to MB
    private static long bytesToMB(long bytes) {
        return bytes / (1024 * 1024);
    }
}

