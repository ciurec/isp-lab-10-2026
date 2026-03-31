package isp.lab5.old.exercise3.old;

public class PressureSensor extends Sensor {

    private double pressure;

    public PressureSensor(String installLocation, String name, double pressure) {
        super(installLocation, name);
        this.pressure = pressure;
    }

    public double getPressure() {
        return pressure;
    }

    public void setPressure(double pressure) {
        this.pressure = pressure;
    }

    @Override
    public double getValue() {
        return 0;
    }

    @Override
    public String toString() {
        return "PressureSensor{installLocation='" + getInstallLocation() + "', name='" + getName()
                + "', pressure=" + pressure + "}";
    }
}

