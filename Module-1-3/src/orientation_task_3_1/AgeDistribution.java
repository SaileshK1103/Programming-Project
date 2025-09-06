package orientation_task_3_1;

import java.util.Random;

public class AgeDistribution {
    private static final int REITERATIONS = 1000;
    private static final int MAX_AGE = 35;

    // cumulative percentage (1–100), mapped age
    private static final int[][] AGE_DISTRIBUTION = {
            {16, 20},   // 16% → age 20
            {34, 21},   // 18%
            {52, 22},   // 18%
            {68, 23},   // 16%
            {82, 24},   // 14%
            {89, 25},   // 7%
            {94, 26},   // 5%
            {96, 28},   // 2%
            {98, 30},   // 2%
            {100, MAX_AGE} // 2%
    };

    private final int[] generatedAges = new int[MAX_AGE + 1];
    private final Random random = new Random();

    public void runSimulation() {
        for (int i = 0; i < REITERATIONS; i++) {
            int randomPercent = random.nextInt(100) + 1; // [1..100]
            int age = mapToAge(randomPercent);
            generatedAges[age]++;
        }
    }

    private int mapToAge(int x) {
        int j = 0;
        while (x > AGE_DISTRIBUTION[j][0]) {
            j++;
        }
        return AGE_DISTRIBUTION[j][1];
    }

    public void printResults() {
        System.out.println("Age  Count     %-Share");
        for (int age = 0; age <= MAX_AGE; age++) {
            if (generatedAges[age] > 0) {
                double percent = (double) generatedAges[age] / REITERATIONS * 100;
                System.out.printf("%-4d %-8d %-8.2f%n", age, generatedAges[age], percent);
            }
        }
    }

    public static void main(String[] args) {
        AgeDistribution sim = new AgeDistribution();
        sim.runSimulation();
        sim.printResults();
    }
}
