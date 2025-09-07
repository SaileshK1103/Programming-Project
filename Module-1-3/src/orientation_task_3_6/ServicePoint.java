package orientation_task_3_6;

import java.util.LinkedList;

public class ServicePoint {
    private LinkedList<Customer> queue = new LinkedList<>();

    public void addCustomer(Customer c) { queue.add(c); }

    public void serveAll() {
        Clock clock = Clock.getInstance();
        while (!queue.isEmpty()) {
            Customer c = queue.poll();
            c.setDepartureTime(clock.getTime());
            System.out.printf("Customer %d: arrived at %.2f, departed at %.2f, time spent=%.2f%n",
                    c.getId(), c.getArrivalTime(), c.getDepartureTime(), c.timeSpent());
            clock.advanceTime(5); // advance slightly after each service
        }
    }
}
