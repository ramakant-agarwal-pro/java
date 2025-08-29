package org.example;

public class GetAllThePids {
    public static void main(String[] args) {
        ProcessHandle processHandle = ProcessHandle.current();
        System.out.println(Thread.currentThread().getName() + " pid is " + processHandle.pid());
        String currentUser = System.getProperty("user.name");
        System.out.println("current user : " + currentUser);
        ProcessHandle.allProcesses()
                .filter(ph-> ph.info().user().orElse("").equals(currentUser))
                .forEach(ph-> {
                    long pid  = ph.pid();
                    String command = ph.info().command().orElse("Unknown");
                    System.out.println("PID: " + pid + ", Command: " + command);
                });
    }
}
