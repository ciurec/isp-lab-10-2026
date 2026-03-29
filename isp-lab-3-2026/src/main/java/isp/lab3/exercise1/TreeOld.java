package isp.lab3.exercise1;

import java.util.Objects;

public class TreeOld {

    private int height;

    TreeOld(int height) {
        this.height = height;
    }

    public void grow(int meters) {
        this.height += meters;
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
        TreeOld treeOld = (TreeOld) o;
        return height == treeOld.height;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(height);
    }

    public int getHeight() {
        return this.height;
    }


}
