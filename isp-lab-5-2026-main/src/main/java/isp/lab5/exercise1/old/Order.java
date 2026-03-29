package isp.lab5.exercise1.old;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private static final int MAX_PRODUCTS = 10;

    private String orderId;
    private LocalDateTime date;
    private Double totalPrice;
    private Customer customer;
    private final List<Product> products;

    public Order(String orderId, LocalDateTime date, Customer customer) {
        this.orderId = orderId;
        this.date = date;
        this.customer = customer;
        this.totalPrice = 0.0;
        this.products = new ArrayList<Product>();
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public void addProduct(Product product) {
        if (products.size() >= MAX_PRODUCTS) {
            throw new IllegalStateException("An order cannot contain more than 10 products.");
        }

        products.add(product);
        totalPrice += product.getPrice();
    }

    @Override
    public String toString() {
        return "Order{orderId='" + orderId + "', date=" + date + ", totalPrice=" + totalPrice
                + ", customer=" + customer + ", products=" + products + "}";
    }
}

