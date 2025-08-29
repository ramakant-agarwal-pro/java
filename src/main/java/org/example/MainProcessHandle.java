package org.example;

public class MainProcessHandle {
    public static void main(String[] args) throws InterruptedException {
        ProcessHandle processHandle = ProcessHandle.current();
        System.out.println(Thread.currentThread().getName() + " pid is " + processHandle.pid());
        new Thread(()-> {
            try {
                SubProcess.subProcess();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).start();
        System.out.println(Thread.currentThread().getName() + " sleeping");
        Thread.sleep(20000L);
        System.out.println(Thread.currentThread().getName() + " woke up");

    }
}
