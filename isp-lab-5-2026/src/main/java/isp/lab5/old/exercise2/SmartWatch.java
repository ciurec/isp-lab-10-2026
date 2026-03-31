package isp.lab5.old.exercise2;

public class SmartWatch implements Chargeable {

    private final int CHARGE_RATE = 2;
    private int batteryLevel;

    @Override
    public void charge(int duration) {
        if (batteryLevel < MAX_BATTERY_LEVEL) {
            this.batteryLevel += CHARGE_RATE * duration;
        }
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }
}
