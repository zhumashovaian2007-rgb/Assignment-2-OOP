package lab;

public class RepairRobot extends Robot implements IOperable, IRechargeable {
    private final String tool;
    private final int torque;
    private boolean running;

    public RepairRobot(String serial, String name, String tool, int torque) {
        super(serial, name);
        this.tool = tool;
        this.torque = torque;
    }

    public void tightenBolt() { System.out.println(name + " uses " + tool + " at " + torque + " Nm"); }
    @Override public void start() { running = true; }
    @Override public void stop() { running = false; }
    @Override public void recharge() { restorePower(); }
    @Override public int batteryLevel() { return powerLevel(); }
    @Override public String describe() { return super.describe() + " tool=" + tool; }
    @Override public void performTask() {
        if (running && batteryLevel() > 0) { tightenBolt(); consumePower(); }
    }
    @Override public String toString() { return describe(); }
}
