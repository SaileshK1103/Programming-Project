package orientation_task_1_6;

public class OrientationTask_1_6 {
    public static void main(String[] args) {
        // run 3 trials to show variability
        for (int trial = 1; trial <= 3; trial++) {
            System.out.println("\n=== Trial " + trial + " ===");
            ServicePoint sp = new ServicePoint();
            CustomerGenerator gen = new CustomerGenerator(sp);

            gen.generate(8); // create 8 customers at start

            // serve with service times between 80 ms and 220 ms
            sp.serve(80, 220);

            System.out.printf("Served %d customers. Average service time = %.2f ms%n",
                    sp.getServedCount(), sp.averageServiceTimeMs());
        }
    }
}
