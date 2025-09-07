package orientation_task_3_6;

import java.util.concurrent.atomic.AtomicInteger;

public class Customer {
    private static final AtomicInteger Next_Id = new AtomicInteger(1);
    private int id;
    private double arrivalTime;
    private double departureTime;

    public Customer() { id = Next_Id.getAndIncrement(); }

    public int getId() { return id; }
    public double getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(double t) { arrivalTime = t; }
    public double getDepartureTime() { return departureTime; }
    public void setDepartureTime(double t) { departureTime = t; }
    public double timeSpent() { return departureTime - arrivalTime; }
}
