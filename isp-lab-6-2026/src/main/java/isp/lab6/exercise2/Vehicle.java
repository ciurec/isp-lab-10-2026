package isp.lab6.exercise2;

import java.util.Objects;

public class Vehicle {
    private final String vin;
    private final String licensePlate;
    private final String make;
    private final String model;
    private final int year;

    public Vehicle(String vin, String licensePlate, String make,
                   String model, int year) {
        if (vin == null || vin.trim().isEmpty()) {
            throw new IllegalArgumentException("VIN cannot be empty");
        }
        this.vin = vin;
        this.licensePlate = licensePlate;
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public String getVin() {
        return vin;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Vehicle)) {
            return false;
        }
        Vehicle vehicle = (Vehicle) o;
        return Objects.equals(vin, vehicle.vin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vin);
    }

    @Override
    public String toString() {
        return "Vehicle{vin='" + vin + "', licensePlate='" + licensePlate + "', make='" + make
            + "', model='" + model + "', year=" + year + "}";
    }
}

