package isp.lab6.exercise3;

import java.util.Collections;
import java.util.Map;

public class ActiveSession {
    private final String username;
    private Map<Product, Integer> shoppingCart;

    public ActiveSession(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public Map<Product, Integer> getShoppingCart() {
        return Collections.unmodifiableMap(shoppingCart);
    }

    public void addToCart(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }

        int currentQuantity = shoppingCart.getOrDefault(product, 0);
        shoppingCart.put(product, currentQuantity + quantity);
    }

    public void clearCart() {
        shoppingCart.clear();
    }
}

