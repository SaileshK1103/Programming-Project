package orientation_task_3_6;

import eduni.distributions.Uniform;

public class Orientation_task_3_Test {
    public static void main(String[] args) {
        Clock clock = Clock.getInstance();
        EventList eventList = new EventList();
        // Create a uniform generator between 0 and 1
        Uniform uniform = new Uniform( 0.0, 1.0);
        ArrivalProcess arrivalProcess = new ArrivalProcess(EventType.Arrival, uniform);

        // Generate 10 arrival events
        for (int i = 0; i < 10; i++) {
            arrivalProcess.generateNextArrival(eventList);
        }

        // Print event list
        System.out.println("Generated events:");
        eventList.printAllEvents();

        // Process events: create customers and add to service point
        ServicePoint sp = new ServicePoint();
        while (!eventList.isEmpty()) {
            Event e = eventList.getNextEvent();
            clock.setTime(e.getTime());  // mark event time on clock
            Customer c = new Customer();
            c.setArrivalTime(clock.getTime());
            sp.addCustomer(c);
        }

        // Advance clock slightly
        clock.advanceTime(5);

        // Serve all customers
        System.out.println("\nServing customers:");
        sp.serveAll();
    }
}
