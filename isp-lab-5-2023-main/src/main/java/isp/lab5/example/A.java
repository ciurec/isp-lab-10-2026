package isp.lab5.example;

public interface A {

    default void foo(){
        System.out.println("foo from A");
    }
}
