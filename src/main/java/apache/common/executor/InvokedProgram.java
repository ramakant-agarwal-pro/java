package apache.common.executor;

import java.util.Date;

public class InvokedProgram {
    public static void main(String[] args) {
        ProcessHandle processHandle = ProcessHandle.current();
        System.out.println(Thread.currentThread().getName() + " InvokedProgram is " + processHandle.pid());
        System.out.println("Thread :"+ Thread.currentThread().getName() + "  is running InvokedProgram... at " + new Date());

        new Thread(()-> InvokedSubProgram1.subProgMethod()).start();
        // Simulate hanging by sleeping for a long time
        try {
            Thread.sleep(100000); // Sleep indefinitely to simulate a hanging process
        } catch (InterruptedException e) {
            System.out.println("InvokedProgram interrupted and exiting.");
        }

    }


}

