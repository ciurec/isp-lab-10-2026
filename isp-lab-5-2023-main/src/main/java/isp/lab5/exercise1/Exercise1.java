package isp.lab5.exercise1;

import java.time.LocalDateTime;

public class Exercise1 {

    public static void main(String[] args) {
        Address address = new Address("Memorandumului 28", "Cluj-Napoca");
        Customer customer = new Customer("C-100", "Catalin", "0712345678", address);

        Product phone = new Product("P-101", "Phone", 2799.99, ProductCategory.ELECTRONICS);
        Product doll = new Product("P-205", "Doll", 59.90, ProductCategory.TOYS);

        Order order = new Order("O-900", LocalDateTime.now(), customer);
        order.addProduct(phone);
        order.addProduct(doll);

        System.out.println(address);
        System.out.println(customer);
        System.out.println(order);
    }
}
