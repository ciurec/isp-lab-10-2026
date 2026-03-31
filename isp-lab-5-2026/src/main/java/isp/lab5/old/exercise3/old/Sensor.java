package isp.lab5.old.exercise3.old;

public abstract class Sensor {

    private String installLocation;
    private String name;

    public Sensor(String installLocation, String name) {
        this.installLocation = installLocation;
        this.name = name;
    }

    public String getInstallLocation() {
        return installLocation;
    }

    public void setInstallLocation(String installLocation) {
        this.installLocation = installLocation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract double getValue();

    @Override
    public String toString() {
        return "Sensor{installLocation='" + installLocation + "', name='" + name + "'}";
    }
}

