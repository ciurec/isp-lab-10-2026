package isp.lab3.exercise3;

public class Vehicle {

    private String model;
    private String type;
    private int speed;
    private char fuelType;
    private static int counter = 0;

    Vehicle(String model, String type, int speed, char fuelType) {

        if (fuelType != 'B' && fuelType != 'D') {
            throw new IllegalArgumentException("fuelType must be B or D");
        }
        this.model = model;
        this.type = type;
        this.speed = speed;
        this.fuelType = fuelType;
        counter++;
    }

    public static int getCounter() {
        return counter;
    }

    public String getModel() {

        return this.model;
    }

    public void setModel(String model) {

        this.model = model;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null && getClass() != obj.getClass()) {
            return false;
        }
        Vehicle vehicle = (Vehicle) obj;
        return this.model.equals(vehicle.getModel());

    }

    @Override
    public int hashCode() {
        return this.model.hashCode();
    }

    @Override
    public String toString() {
        return this.model + " " + this.type;
    }
}
