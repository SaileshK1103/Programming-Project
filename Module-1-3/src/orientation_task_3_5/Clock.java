package orientation_task_3_5;

public class Clock {
    private static Clock instance;
    private double time;

    // private constructor prevents instantiation
    private Clock() {
        this.time = 0.0;
    }

    // static method to get the single instance
    public static Clock getInstance() {
        if (instance == null) {
            instance = new Clock();
        }
        return instance;
    }

    public double getTime() {
        return time;
    }

    public void setTime(double time) {
        this.time = time;
    }

    // move clock forward
    public void advanceTime(double dt) {
        this.time += dt;
    }
}
