package isp.lab5.old.exercise1.old;

import isp.lab5.old.exercise1.ProductCategory;

public class Product {
    private String productId;
    private String name;
    private double price;
    private ProductCategory productCategory;

    public Product(String productId, String name, double price, ProductCategory productCategory) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.productCategory = productCategory;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Product{productId='" + productId + "', name='" + name + "', price=" + price
                + ", productCategory=" + productCategory + "}";
    }
}

