package isp.lab5.exercise2;

public class Exercise2 {
    public static void main(String[] args) {
        Chargeable smartWatch = new SmartWatch();
        smartWatch.charge(10);
        System.out.println(smartWatch.getBatteryLevel());


        Chargeable laptop = new Laptop();
        laptop.charge(10);
        System.out.println(laptop.getBatteryLevel());
    }
}
