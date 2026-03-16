package isp.lab3.example;

import java.util.Objects;

public class Car {

    private int speed;
    private String color;
    public static final int WHEELS = 4;

    private static final Car INSTANCE = new Car();

    private Car(){}

//    Car(int speed, String color){
//        this.speed = speed;
//        this.color = color;
//    }

    public static Car getInstance(){
        return INSTANCE;
    }

    @Override
    public String toString() {
        return "Car{" +
                "speed=" + speed +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return speed == car.speed && Objects.equals(color, car.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(speed, color);
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

}
