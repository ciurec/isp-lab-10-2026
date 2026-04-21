package isp.lab5.exercise2;

/**
 * @author Radu Miron
 */
public interface Chargeable {

    int MAX_BATTERY_LEVEL = 100;

    int getBatteryLevel();

    void charge(int duration);

}
