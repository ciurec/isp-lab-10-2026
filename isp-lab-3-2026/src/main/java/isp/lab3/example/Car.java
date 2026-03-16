package isp.lab3.example;

import java.util.Objects;

public class Car {

    private String color;
    private int speed;
    public static final int WHEELS = 4;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public Car(){
        System.out.println("Car created");
    }

    public Car(String color,int speed){
        this.color = color;
        this.speed = speed;
    }

    @Override
    public String toString(){
        return "Car with color: " + color + " and speed: " + speed;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return speed == car.speed;
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, speed);
    }
}
