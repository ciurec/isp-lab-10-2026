package isp.lab5.exercise2;

public class SmartWatch implements Chargeable {

    private int chargeRate = 2;
    private int batteryLevel = 0;

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public void charge(int duration) {
        batteryLevel += chargeRate * duration;
    }
}
