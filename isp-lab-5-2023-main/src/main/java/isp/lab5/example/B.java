package isp.lab5.example;

public interface B extends A {

    @Override
    default void foo(){
       System.out.println("foo from B");
   }
}
