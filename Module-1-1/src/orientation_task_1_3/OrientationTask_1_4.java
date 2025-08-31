package orientation_task_1_3;

/**
 * Test program for the customer class.
 * Demonstrates start/end times and timeSpent
 */
public class OrientationTask_1_4 {
    public static void main(String[] args) throws InterruptedException {
        Customer c = new Customer();
        System.out.println("Created customer id="+c.getId());

        // Arrival time
        c.setArrivalTimeNanos(System.nanoTime());
        // Simulate waiting in queue(50 ms)
        Thread.sleep(50);
        // Service starts
        c.setServiceStartNanos(System.nanoTime());
        // Simulate service duration (120 ms)
        Thread.sleep(120);
        // service ends
        c.setServiceEndNanos(System.nanoTime());
        // Calculate metrics
        double responseMs = c.timeSpentNanos() / 1_000_000.0; // end arrival
        double serviceMs = c.serviceTimeNanos() / 1_000_000.0; // end start
        System.out.printf("Customer %d: response ~%.2f ms, service ~%.2f ms%n", c.getId(), responseMs, serviceMs);

        // second customer
        Customer c2 = new Customer();
        c2.setArrivalTimeNanos(System.nanoTime());
        Thread.sleep(30);
        c2.setServiceStartNanos(System.nanoTime());
        Thread.sleep(100);
        c2.setServiceEndNanos(System.nanoTime());

        double responseMs2 = c2.timeSpentNanos() / 1_000_000.0;
        double serviceMs2 = c2.serviceTimeNanos() / 1_000_000.0;

        System.out.printf("Customer %d: response ~%.2f ms, service ~%.2f ms%n",
                c2.getId(),responseMs2, serviceMs2);

    }
}
