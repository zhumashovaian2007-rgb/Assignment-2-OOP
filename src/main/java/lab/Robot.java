package lab;

import java.util.Objects;

public abstract class Robot {
    private final String serial;
    protected final String name;
    private final BatteryPack battery;

    protected Robot(String serial, String name) {
        this.serial = Objects.requireNonNull(serial);
        this.name = Objects.requireNonNull(name);
        this.battery = new BatteryPack();
    }

    public final String getSerial() { return serial; }
    public String describe() { return name + " [" + serial + "]"; }
    public abstract void performTask();
    protected void consumePower() { battery.consume(); }
    protected void restorePower() { battery.recharge(); }
    protected int powerLevel() { return battery.level(); }
}
