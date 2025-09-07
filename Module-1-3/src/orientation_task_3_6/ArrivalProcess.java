package orientation_task_3_6;

import eduni.distributions.Uniform;


public class ArrivalProcess {
    private Uniform rng;   // uniform random generator
    private EventType eventType;
    private double lastArrivalTime;

    public ArrivalProcess(EventType eventType, Uniform rng) {
        this.eventType = eventType;
        this.rng = rng;
        this.lastArrivalTime = 0.0;
    }

    public void generateNextArrival(EventList eventList) {
        double interArrival = 1.0 + rng.sample() * 4.0; // Uniform 1–5 min
        lastArrivalTime += interArrival;

        // Create the new event
        Event newEvent = new Event(lastArrivalTime, eventType);
        eventList.addEvent(newEvent);
    }

    public double getLastArrivalTime() {
        return lastArrivalTime;
    }
}
