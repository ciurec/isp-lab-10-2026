package isp.lab3.exercise2;

public class Rectangle {

    private int length = 2;
    private int width = 1;
    private String color = "red";


    public Rectangle(int length, int width) {
        this.length = length;
        this.width = width;
    }

    public Rectangle(int length, String color, int width) {
        this.length = length;
        this.color = color;
        this.width = width;
    }

    public int getLength() {
        return this.length;
    }

    public int getWidth() {
        return this.width;
    }

    public String getColor() {
        return this.color;
    }
}
