package isp.lab6.exercise3;

import org.junit.Test;

import java.util.Comparator;
import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class TestExercise3 {

    @Test
    public void testRegisterLoginAndAddToCart() {
        OnlineStore store = new OnlineStore();
        LoginSystem loginSystem = new LoginSystem(store);

        assertTrue(loginSystem.register("ana", "pass"));
        assertTrue(loginSystem.login("ana", "pass"));

        Product product = store.getProducts().get(0);
        assertTrue(store.addToCart("ana", product, 2));
    }

    @Test
    public void testAddToCartFailsWithoutSession() {
        OnlineStore store = new OnlineStore();

        Product product = store.getProducts().get(0);
        assertFalse(store.addToCart("missing", product, 1));
    }

    @Test
    public void testProductsSortedByPrice() {
        OnlineStore store = new OnlineStore();

        List<Product> sorted = store.getProductsSorted(Comparator.comparing(Product::getPrice));

        for (int i = 1; i < sorted.size(); i++) {
            assertTrue(sorted.get(i - 1).getPrice() <= sorted.get(i).getPrice());
        }
    }

    @Test
    public void testCheckoutClearsCart() {
        OnlineStore store = new OnlineStore();
        LoginSystem loginSystem = new LoginSystem(store);

        loginSystem.register("maria", "1234");
        loginSystem.login("maria", "1234");

        Product product = store.getProducts().get(1);
        assertTrue(store.addToCart("maria", product, 3));

        String firstCheckout = store.checkout("maria");
        String secondCheckout = store.checkout("maria");

        assertTrue(firstCheckout.startsWith("Checkout successful."));
        assertTrue(secondCheckout.equals("Cart is empty."));
    }
}

