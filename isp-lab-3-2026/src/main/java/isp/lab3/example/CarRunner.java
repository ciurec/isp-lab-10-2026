package isp.lab3.example;


public class CarRunner {
    public static void main(String[] args) {

        Car car1 = new Car();
        car1.setSpeed(100);
        car1.setColor("red");
        System.out.println("Speed of car 1 " + car1.getSpeed());

        Car car2 = new Car();
        car2.setSpeed(140);
        car2.setColor("blue");
        System.out.println("Speed of car  " + car2.getSpeed());

        Car car3 = new Car(100, "Red");

        System.out.println("Details of car 3: " + car3);

        System.out.println("Car 1 equals Car2 " + car1.equals(car2));

        System.out.println("Static field called with class name " + Car.WHEELS);

        System.out.println("Static field called with car 1 " + car1.WHEELS);

    }
}
