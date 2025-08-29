package org.example;

public class SubProcess {
    public static void subProcess() throws InterruptedException {
        ProcessHandle processHandle = ProcessHandle.current();
        System.out.println(Thread.currentThread().getName() + " pid is " + processHandle.pid());
        System.out.println(Thread.currentThread().getName() + " sleeping");
        Thread.sleep(40000L);
        System.out.println(Thread.currentThread().getName() + " woke up");
    }
}
