package isp.lab3.exercise4;

public class MyPoint {

    private int x;
    private int y;
    private int z;

    public MyPoint(int x, int y, int z) {
        this.x = 0;
        this.y = 0;
        this.z = 0;
    }

    public int getX() {
        return x;
    }

    private double getDistance(int x, int y, int z) {
        return 0d;
    }

    private double getDistance(MyPoint anotherPoint) {
        return 0d;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }
}
