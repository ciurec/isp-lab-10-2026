package isp.lab3.example;

public class MainCar {
    public static void main(String[] args) {
        Car car1 = new Car();
        car1.setColor("Blue");

        Car car2 = new Car();
        car2.setColor("Red");
        System.out.println("called with class name " + Car.WHEELS);
        System.out.println("caleld with car1 " + car1.WHEELS);
        System.out.println("caleld with car2 " + car2.WHEELS);
        System.out.println("caleld with car1 " + car1.getColor());
        System.out.println("caleld with car2 " + car2.getColor());

        Car car3 = new Car("Red", 150);
        Car car4 = new Car("Bluw", 150);
        System.out.println(car3);
        System.out.println(car3.equals(car4));

    }
}
