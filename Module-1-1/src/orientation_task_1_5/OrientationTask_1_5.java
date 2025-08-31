package orientation_task_1_5;

import orientation_task_1_3.Customer;

import java.util.LinkedList;
import java.util.Scanner;

public class OrientationTask_1_5 {
    public static void main(String[] args) {
        LinkedList<Customer> queue = new LinkedList<>();
        Scanner input = new Scanner(System.in);

        System.out.println("Commands: enqueue (e), dequeue (d), size (s), quit (q)");
        while (true) {
            System.out.println("> ");
            String command = input.nextLine().trim().toLowerCase();
            switch (command) {
                case "enqueue": case "e": {
                    Customer customer = new Customer();
                    customer.setArrivalTimeNanos(System.nanoTime());
                    queue.addFirst(customer);
                    System.out.printf("Enqueued customer %d. Queue size=%d%n", customer.getId(), queue.size());
                    break;
                }
                case "dequeue": case "d": {
                    if (queue.isEmpty()) {
                        System.out.println("Queue is empty.");
                    } else {
                        Customer c = queue.removeLast(); // FIFO: remove the oldest (tail)
                        long dequeuedAt = System.nanoTime();
                        // For this simple task we consider time spent in queue = now - arrival
                        double waitMs = (dequeuedAt - c.getArrivalTimeNanos()) / 1_000_000.0;
                        System.out.printf("Dequeued customer %d. Time in queue ≈ %.2f ms. Queue size=%d%n",
                                c.getId(), waitMs, queue.size());
                    }
                    break;
                }
                case "size": case "s":
                    System.out.println("Queue size=" + queue.size());
                    break;
                case "quit": case "q":
                    System.out.println("Exiting.");
                    input.close();
                    return;
                default:
                    System.out.println("Unknown command. Use e/d/s/q.");
            }
        }
    }
}
