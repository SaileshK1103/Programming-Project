package orientation_task_1_6;

import orientation_task_1_3.Customer;

import java.util.LinkedList;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Serve all customers currently in the queue.
 * service times sampled uniformly between minMs and maxMs (inclusive).
 */

public class ServicePoint {
    private final LinkedList<Customer> queue = new LinkedList<>();
    private long totalServiceTimeNanos = 0;
    private long servedCount = 0;

    public void addToQueue(Customer c){
        queue.addFirst(c);
    }
    public Customer removeFromQueue(){
        return queue.removeLast();
    }

    public boolean isEmpty(){
        return queue.isEmpty();
    }
    public int queueLength(){
        return queue.size();
    }

    public void serve(int minMs, int maxMs){
        while(!queue.isEmpty()){
            Customer c = removeFromQueue();
            // Service starts now
            c.setServiceStartNanos(System.nanoTime());

            // Waiting time is serviceStart arrival
            double waitingMs = (c.getServiceStartNanos() - c.getArrivalTimeNanos()) /1_000_000.0;

            long serviceMs = ThreadLocalRandom.current().nextLong(minMs, maxMs + 1);
            try {
                Thread.sleep(serviceMs);
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            c.setServiceEndNanos(System.nanoTime());

            double serviceTimeMs = c.serviceTimeNanos() / 1_000_000.0;
            double responseMs = c.timeSpentNanos() / 1_000_000.0;

            totalServiceTimeNanos += c.serviceTimeNanos();
            servedCount++;

            System.out.printf("Customer %d | wait=%.2f ms | service=.2f ms | response=%.2f ms%n",
                    c.getId(), waitingMs, serviceTimeMs, responseMs);

        }
    }

    public double averageServiceTimeMs(){
        if(servedCount == 0){
            return 0.0;
        }
        return (totalServiceTimeNanos / 1_000_000.0) / servedCount;
    }
    public long getServedCount(){
        return servedCount;
    }
}
