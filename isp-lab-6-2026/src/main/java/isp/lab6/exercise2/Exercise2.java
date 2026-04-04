package isp.lab6.exercise2;

public class Exercise2 {
    public static void main(String[] args) {
        VehicleRegistry registry = new VehicleRegistry();

        registry.addVehicle(new Vehicle("VIN100", "CJ10ABC", "Dacia", "Duster", 2021));
        registry.addVehicle(new Vehicle("VIN101", "CJ11DEF", "Toyota", "Corolla", 2020));
        registry.addVehicle(new Vehicle("VIN102", "CJ99XXX", "Ford", "Focus", 2019));
//
//        System.out.println("Contains VIN101: " + registry.containsVin("VIN101"));
//        registry.removeVehicleByVin("VIN101");
//        System.out.println("Contains VIN101 after remove: " + registry.containsVin("VIN101"));

        registry.displayVehicles();
    }
}
