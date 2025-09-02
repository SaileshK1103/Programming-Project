package orientation_task_2_1;

public class OrientationTask_2_Test {
    public static void main(String[] args) {
        EventList eventList = new EventList();

        // Generate some events
        eventList.addEvent(new Event(5.0, EventType.Arrival));
        eventList.addEvent(new Event(2.0, EventType.Departure));
        eventList.addEvent(new Event(3.5, EventType.Arrival));

        System.out.println("All events in list (ordered): ");
        eventList.printEvents();

        System.out.println("\nProcessing events in chronological order:");
        while (!eventList.isEmpty())
        {
            Event e = eventList.getNextEvent();
            System.out.println("Processing " + e);
        }
    }
}
