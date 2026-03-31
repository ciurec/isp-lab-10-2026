package isp.lab5.old.exercise2.old;

public interface ChargeableOld {
    int BATTERY_CAPACITY = 100;
    int getBatteryLevel();
    void charge(int duration);
}
