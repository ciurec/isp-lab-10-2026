package isp.lab3.exercise1;

import java.util.Objects;

public class Tree {

    private int height;

    Tree() {
        this.height = 15;
    }

    public void grow(int meters) {
        if (meters >= 1) {
            this.height += meters;
        } else {
            System.out.println("The tree cannot grow with a negative value or zero.");
        }
    }

    @Override
    public String toString() {
        return "Tree {" +
                "height=" + height +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Tree tree = (Tree) o;
        return height == tree.height;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(height);
    }

    public int getHeight() {
        return this.height;
    }

}
