package isp.lab5.old.exercise1;

import isp.lab5.old.exercise1.old.Order;
import isp.lab5.old.exercise1.old.Product;
import java.util.List;

public class Exercise1 {

    public static void main(String[] args) {

        Product product1 = new Product("P001", "T-Shirt", 19.99, ProductCategory.ELECTRONICS);
        Product product2 = new Product("P001", "T-Shirt", 19.99, ProductCategory.ELECTRONICS);
        Product product3 = new Product("P001", "T-Shirt", 19.99, ProductCategory.ELECTRONICS);
        Product product4 = new Product("P001", "T-Shirt", 19.99, ProductCategory.ELECTRONICS);
        List<Product> productList = List.of(product1, product2, product3, product4);



        Order order1 = new Order("O001", null, null, productList);

        System.out.println(productList);

        ProductCategory productCategory = ProductCategory.FASHION;
    }
}
