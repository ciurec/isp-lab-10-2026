package isp.lab5.old.exercise3.old;

import java.util.ArrayList;
import java.util.List;

public class MonitoringService {

    private static final int MAX_SENSORS = 10;
    private List<Sensor> sensors;

    public MonitoringService() {
        this.sensors = new ArrayList<>();
    }

    public void addSensor(Sensor sensor) {
        if (sensors.size() < MAX_SENSORS) {
            sensors.add(sensor);
        } else {
            System.out.println("Cannot add more sensors. Maximum capacity (" + MAX_SENSORS + ") reached.");
        }
    }

    public List<Sensor> getSensors() {
        return sensors;
    }

    public double getAvarageTemperatureSensors() {

        return 0;
    }

    public double getAvarageAllSensors() {
        if (sensors.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (Sensor sensor : sensors) {
            sum += sensor.getValue();
        }
        return sum / sensors.size();
    }

    @Override
    public String toString() {
        return "MonitoringService{sensors=" + sensors + "}";
    }
}

