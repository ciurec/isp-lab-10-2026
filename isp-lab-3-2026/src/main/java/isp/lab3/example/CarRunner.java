package isp.lab3.example;

public class CarRunner {
    public static void main(String[] args) {

        Car car1 = new Car();
        car1.setSpeed(100);
        car1.setColor("blue");

        Car car2 = new Car(100, "red");

        System.out.println("Car with speed " + car1.getSpeed());

        System.out.println(car1);
        System.out.println(car2);
        System.out.println("Car 1 equals Car 2: " + car1.equals(car2));
        System.out.println("Wheels called with class name: " + Car.WHEELS);
        System.out.println("Wheels called with object reference: " + car1.WHEELS);
    }
}
