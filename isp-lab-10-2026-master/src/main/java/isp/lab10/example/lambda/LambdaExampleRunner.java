package isp.lab10.example.lambda;

public class LambdaExampleRunner {
    public static void main(String[] args) {

        Printable printable1 = new Printer();
        printable1.print();

        Printable printable2 = new Printable() {

            @Override
            public void print() {
                System.out.println("Printing from anonymous class");
            }

//            @Override
//            public void scan() {
//                // not implemented
//            }

        };
        printable2.print();


        Printable printable3 = () -> System.out.println("Printing from lambda expression");

        printable3.print();
    }
}
