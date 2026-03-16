package isp.lab3.example;

public class CarRunner {
    public static void main(String[] args) {
        Car car1 =  Car.getInstance();
        Car carX =  Car.getInstance();

        System.out.println(car1 == carX);
//        Car car2 = new Car(120, "red");
//
//        Car car3 = new Car(140, "blue");
//
//        System.out.println(car2);
//        System.out.println(car3);
//        System.out.println("called with class name " + Car.WHEELS);
//        System.out.println("called with object  " + car2.WHEELS);
//        System.out.println("called with object  " + car3.WHEELS);

    }
}
