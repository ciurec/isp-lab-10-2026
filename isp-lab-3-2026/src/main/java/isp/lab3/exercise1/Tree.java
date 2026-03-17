package isp.lab3.exercise1;

public class Tree {

    private int height;

    public Tree() {
        this.height = 15;
    }

    public void grow(int height) {
        if (height >= 1) {
            this.height += height;
        } else {
            System.out.println("Height must be greater than or equal to 1");
        }
    }

    @Override
    public String toString() {
        return "Tree{" +
                "height=" + height +
                '}';
    }

    public int getHeight() {
        return height;
    }
}
