package isp.lab5.old.exercise3.old;

public class TemperatureSensor extends Sensor {

    private double temperature;

    public TemperatureSensor(String installLocation, String name, double temperature) {
        super(installLocation, name);
        this.temperature = temperature;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    @Override
    public double getValue() {
        return temperature;
    }

    @Override
    public String toString() {
        return "TemperatureSensor{installLocation='" + getInstallLocation() + "', name='" + getName()
                + "', temperature=" + temperature + "}";
    }
}

