package isp.lab5.old.exercise1.old;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private static final int NUMBER_OF_PRODUCTS = 10;

    private String orderId;
    private LocalDateTime date;
    private double totalPrice;
    private Customer customer;
    private final List<Product> products;

    public Order(String orderId, LocalDateTime date, Customer customer, List<Product> productList) {
        if (productList.size() != NUMBER_OF_PRODUCTS || customer == null) {
            throw new IllegalArgumentException("An order must contain exactly 10 products. Provided: " + productList.size());
        }
        this.orderId = orderId;
        this.date = date;
        this.customer = customer;
        this.products = new ArrayList<>(productList);
        for (Product p : products) {
            this.totalPrice += p.getPrice();
        }
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId='" + orderId + '\'' +
                ", date=" + date +
                ", totalPrice=" + totalPrice +
                ", customer=" + customer +
                ", products=" + products +
                '}';
    }
}

