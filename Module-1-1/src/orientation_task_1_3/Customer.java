package orientation_task_1_3;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Customer model.
 * - id: auto increment starting from 1
 * - arrivalTimeNanos: when customer enters the system / queue
 * - serviceStartNanos: when service begins
 * - serviceEndNanos: when service finishes (same as departure)
 *
 * Methods:
 * - getters / setters
 * - timeSpentNanos() => response time = serviceEnd - arrival
 * - serviceTimeNanos() => serviceEnd - serviceStart
 */
public class Customer {
    private static final AtomicInteger Next_Id = new AtomicInteger(1);
    private int id;
    private long arrivalTimeNanos;
    private long serviceStartNanos;
    private long serviceEndNanos;

    public Customer(){
        this.id = Next_Id.getAndIncrement();
    }

    public int getId() {
        return id;
    }

    // Arrival
    public void setArrivalTimeNanos(long t){
        this.arrivalTimeNanos = t;
    }
    public long getArrivalTimeNanos() {
        return arrivalTimeNanos;
    }

    // Service start
    public void setServiceStartNanos(long t){
        this.serviceStartNanos = t;
    }
    public long getServiceStartNanos() {
        return serviceStartNanos;
    }
    //service end (departure)
    public void setServiceEndNanos(long t){
        this.serviceEndNanos = t;
    }
    public long getServiceEndNanos() {
        return serviceEndNanos;
    }

    // Response time
    public long timeSpentNanos(){
        return serviceEndNanos - arrivalTimeNanos;
    }
    // Service time
    public long serviceTimeNanos(){
        return serviceEndNanos - serviceStartNanos;
    }
}
