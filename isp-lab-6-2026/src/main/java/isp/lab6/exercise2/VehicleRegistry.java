package isp.lab6.exercise2;

import java.util.HashSet;
import java.util.Set;

public class VehicleRegistry {
    private final Set<Vehicle> vehicles;

    public VehicleRegistry() {
        this.vehicles = new HashSet<>();
    }

    public boolean addVehicle(Vehicle vehicle) {
        if (vehicle == null) {
            return false;
        }
        return vehicles.add(vehicle);
    }

    public boolean removeVehicleByVin(String vin) {
        Vehicle vehicleToRemove = null;
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVin().equals(vin)) {
                vehicleToRemove = vehicle;
            }
        }
        if (vehicleToRemove == null) {
            return false;
        }
        return vehicles.remove(vehicleToRemove);
    }

    public boolean containsVin(String vin) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getVin().equals(vin)) {
                return true;
            }
        }
        return false;
    }

    public Set<Vehicle> getVehicles() {
        return vehicles;
    }

    public void displayVehicles() {
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle);
        }
    }
}

