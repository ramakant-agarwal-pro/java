package apache.common.executor;

import java.util.Date;

public class InvokedSubProgram1 {
    public static void subProgMethod() {
        ProcessHandle processHandle = ProcessHandle.current();
        System.out.println(Thread.currentThread().getName() + " InvokedSubProgram1 is " + processHandle.pid());
        System.out.println("Thread :"+ Thread.currentThread().getName() + "  is running InvokedSubProgram1... at " + new Date());

        // Simulate hanging by sleeping for a long time
        try {
            Thread.sleep(50000); // Sleep indefinitely to simulate a hanging process
        } catch (InterruptedException e) {
            System.out.println("InvokedProgram interrupted and exiting.");
        }
    }
}
