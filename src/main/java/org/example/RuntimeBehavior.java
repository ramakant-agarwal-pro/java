package org.example;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class RuntimeBehavior {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("loop count?");
        int loopCount = scanner.nextInt();
        System.out.println("lower limit?");
        int lowerLimit = scanner.nextInt();
        System.out.println("higher limit?");
        int higherLimit = scanner.nextInt();

        for (int i = 1; i <= loopCount; i++) {
            int elementsToAdd = (int) (Math.random() * (higherLimit - lowerLimit)) + lowerLimit;
            System.out.println("\n-----------will add " + elementsToAdd + "---------------");
            List<String> stringLis = new ArrayList<>();
            for (int j = 1; j <= elementsToAdd; j++) {
                stringLis.add("ramakantistryingtoaddabigstringtocheckmemoryusageandverifythejvmusedinformation" + i);
            }

            printMemoryUsage(i);
            Thread.sleep(20000);

        }
    }

    private static void printMemoryUsage(int count) {
        System.out.println("RuntimeBehavior.printMemoryUsag at " + new Date() + " with count of " + count);
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.getRuntime().maxMemory(), totalMemory = runtime.getRuntime().totalMemory(), freeMemory = runtime.getRuntime().freeMemory();
        long jvmUsed = totalMemory - freeMemory;
        System.out.println("maxMemory:" + maxMemory + "(" + inMB(maxMemory) +" MB), totalMemory" + totalMemory + "(" + inMB(totalMemory) + " MB),freeMemory:" + freeMemory + "(" + inMB(freeMemory) + " MB),jvmUsed:" + jvmUsed + "(" + inMB(jvmUsed) + " MB)");
    }

    private static long inMB(long memoryInKb) {
        return memoryInKb/(1024*1024);
    }
}
