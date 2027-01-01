package lab;

public final class BatteryPack {
    private int charge = 100;

    public int level() { return charge; }
    public void recharge() { charge = 100; }
    public void consume() { charge = Math.max(0, charge - 10); }
}
