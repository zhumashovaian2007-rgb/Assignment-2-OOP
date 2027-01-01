package lab;

public class CargoRobot extends Robot implements IOperable, IRechargeable {
    private final double capacityKg;
    private final String cargoType;
    private boolean running;

    public CargoRobot(String serial, String name, double capacityKg, String cargoType) {
        super(serial, name);
        this.capacityKg = capacityKg;
        this.cargoType = cargoType;
    }

    public void transportCargo() { System.out.println(name + " carries " + cargoType + " up to " + capacityKg + " kg"); }
    @Override public void start() { running = true; }
    @Override public void stop() { running = false; }
    @Override public void recharge() { restorePower(); }
    @Override public int batteryLevel() { return powerLevel(); }
    @Override public String describe() { return super.describe() + " cargo=" + cargoType; }
    @Override public void performTask() {
        if (running && batteryLevel() > 0) { transportCargo(); consumePower(); }
    }
    @Override public String toString() { return describe(); }
}
