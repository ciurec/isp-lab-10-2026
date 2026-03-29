package isp.lab5.exercise2;

public interface Chargeable {
    int BATTERY_CAPACITY = 100;
    int getBatteryLevel();
    void charge(int duration);
}
