package isp.lab3.exercise1;

public class Tree {

    private int height;

    Tree(int height) {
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

    public int getHeight() {
        return this.height;
    }

    public static void main(String[] args) {
        Tree tree = new Tree(5);
        tree.grow(5);
        System.out.println(tree);

    }
}
