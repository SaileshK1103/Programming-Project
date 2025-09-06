package orientation_task_3_5;

public class ClockTest {
    public static void main(String[] args) {
        Clock clock = Clock.getInstance();

        System.out.println("Initial time: " + clock.getTime());

        clock.setTime(10.5);
        System.out.println("After setTime(10.5): " + clock.getTime());

        clock.advanceTime(5.0);
        System.out.println("After advanceTime(5.0): " + clock.getTime());
    }
}
