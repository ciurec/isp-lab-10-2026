package isp.lab5.old.exercise2;

/**
 * @author Radu Miron
 */
public interface Chargeable {

    int MAX_BATTERY_LEVEL = 100;

    void charge(int duration);

    int getBatteryLevel();

}
