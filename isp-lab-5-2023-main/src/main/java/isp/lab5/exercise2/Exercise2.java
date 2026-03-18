package isp.lab5.exercise2;

public class Exercise2 {
    public static void main(String[] args) {

        Laptop laptop = new Laptop();
        laptop.charge(10);
        System.out.println(laptop.getBatteryLevel());
    }
}
