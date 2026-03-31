package isp.lab5.old.exercise2;

public class Exercise2 {
    public static void main(String[] args) {

        Chargeable laptop = new Laptop();

        
        Chargeable smartWatch = new SmartWatch();

        laptop.charge(5);


        smartWatch.charge(5);

        System.out.println("Laptop battery level: " + laptop.getBatteryLevel());
        System.out.println("SmartWatch battery level: " + smartWatch.getBatteryLevel());
    }
}
