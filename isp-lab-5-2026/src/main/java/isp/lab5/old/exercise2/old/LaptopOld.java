package isp.lab5.old.exercise2.old;

import isp.lab5.old.exercise2.Chargeable;

public class LaptopOld implements Chargeable {

    private static final double CHARGE_RATE = 2;
    private int batteryLevel;

    @Override
    public int getBatteryLevel() {
        return this.batteryLevel;
    }

    @Override
    public void charge(int duration) {
        batteryLevel = (int) (duration * CHARGE_RATE);

    }
}
