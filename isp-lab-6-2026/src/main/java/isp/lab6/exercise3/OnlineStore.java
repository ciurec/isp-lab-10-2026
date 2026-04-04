package isp.lab6.exercise3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OnlineStore {
    private final List<Product> products;
    private final Map<String, ActiveSession> sessions;

    public OnlineStore() {
        this.products = new ArrayList<>();
        this.sessions = new HashMap<>();
        seedProducts();
    }

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public List<Product> getProductsSorted(Comparator<Product> sortCriteria) {
        List<Product> sorted = new ArrayList<>(products);
        sorted.sort(sortCriteria);
        return sorted;
    }

    void addSession(String username) {
        sessions.put(username, new ActiveSession(username));
    }

    void removeSession(String username) {
        sessions.remove(username);
    }

    public boolean addToCart(String username, Product product, int quantity) {
        ActiveSession session = sessions.get(username);
        if (session == null || !products.contains(product)) {
            return false;
        }

        session.addToCart(product, quantity);
        return true;
    }

    public String checkout(String username) {
        ActiveSession session = sessions.get(username);
        if (session == null) {
            return "No active session.";
        }

        Map<Product, Integer> cart = session.getShoppingCart();
        if (cart.isEmpty()) {
            return "Cart is empty.";
        }

        double total = 0.0;
        for (Map.Entry<Product, Integer> entry : cart.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }

        session.clearCart();
        return "Checkout successful. Total: " + total;
    }

    private void seedProducts() {
        products.add(new Product("Laptop", 3500));
        products.add(new Product("Mouse", 120));
        products.add(new Product("Keyboard", 250));
        products.add(new Product("Headphones", 400));
    }
}

