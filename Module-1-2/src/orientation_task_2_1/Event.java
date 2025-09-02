package orientation_task_2_1;

public class Event implements Comparable<Event> {
    private double time; // Event time
    private EventType type; // Event type

    public Event(double time, EventType type) {
        this.time = time;
        this.type = type;
    }

    public double getTime() {
        return time;
    }

    public EventType getType() {
        return type;
    }

    @Override
    public int compareTo(Event other) {
        return Double.compare(this.time, other.time);
    }

    @Override
    public String toString() {
        return String.format("Event[type=%s, time=%.2f]", type, time);
    }

}
