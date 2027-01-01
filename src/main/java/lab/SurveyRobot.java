package lab;

public class SurveyRobot extends Robot implements IOperable {
    private final int sensorCount;
    private final double surveyRadius;
    private boolean running;

    public SurveyRobot(String serial, String name, int sensorCount, double surveyRadius) {
        super(serial, name);
        this.sensorCount = sensorCount;
        this.surveyRadius = surveyRadius;
    }

    public void mapArea() { System.out.println(name + " maps " + surveyRadius + " m"); }
    @Override public void start() { running = true; }
    @Override public void stop() { running = false; }
    @Override public String describe() { return super.describe() + " survey sensors=" + sensorCount; }
    @Override public void performTask() {
        if (running) { mapArea(); consumePower(); }
    }
    @Override public String toString() { return describe(); }
}
