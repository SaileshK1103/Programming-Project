package orientation_task_1_6;

import orientation_task_1_3.Customer;

public class CustomerGenerator {
    private final ServicePoint servicePoint;

    public CustomerGenerator( ServicePoint sp){
        this.servicePoint = sp;
    }

    public void generate(int n){
        for(int i = 0; i < n; i++){
            Customer c = new Customer();
            c.setArrivalTimeNanos(System.nanoTime());
            servicePoint.addToQueue(c);

            // Small tiny gap so arrival timestamp differ slightly
            try{
                Thread.sleep(5);
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
