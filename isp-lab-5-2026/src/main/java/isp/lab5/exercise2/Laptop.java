package isp.lab5.exercise2;

public class Laptop implements Chargeable {
    private int batteryLevel;
    private final int chargeRate = 4;

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public void charge(int duration) {
        batteryLevel += duration * chargeRate;
    }
}
