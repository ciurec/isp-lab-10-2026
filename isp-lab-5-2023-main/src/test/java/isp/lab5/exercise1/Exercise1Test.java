package isp.lab5.exercise1;

import org.junit.Test;

import java.time.LocalDateTime;

import static org.junit.Assert.assertEquals;

/**
 * @author Radu Miron
 * @version 1
 */
public class Exercise1Test {

    @Test
    public void shouldCreateProductWithGivenValues() {
        Product product = new Product("P-001", "Laptop", 4999.50, ProductCategory.ELECTRONICS);

        assertEquals("P-001", product.getProductId());
        assertEquals("Laptop", product.getName());
        assertEquals(4999.50, product.getPrice(), 0.0001);
        assertEquals(ProductCategory.ELECTRONICS, product.getProductCategory());
    }

    @Test
    public void shouldReturnReadableCategoryDisplayName() {
        assertEquals("Home & Garden", ProductCategory.HOME_AND_GARDEN.toString());
    }

    @Test
    public void shouldCreateCustomerWithAddress() {
        Address address = new Address("Eroilor 1", "Cluj-Napoca");
        Customer customer = new Customer("C-001", "Ana", "0700000000", address);

        assertEquals("C-001", customer.getCustomerId());
        assertEquals("Ana", customer.getName());
        assertEquals("0700000000", customer.getPhone());
        assertEquals("Cluj-Napoca", customer.getAddress().getCity());
    }

    @Test
    public void shouldAddProductsToOrderAndUpdateTotalPrice() {
        Address address = new Address("Eroilor 1", "Cluj-Napoca");
        Customer customer = new Customer("C-001", "Ana", "0700000000", address);
        Order order = new Order("O-001", LocalDateTime.of(2026, 3, 15, 12, 0), customer);

        order.addProduct(new Product("P-001", "Laptop", 5000.00, ProductCategory.ELECTRONICS));
        order.addProduct(new Product("P-002", "Toy Car", 100.00, ProductCategory.TOYS));

        assertEquals(2, order.getProducts().size());
        assertEquals(5100.00, order.getTotalPrice(), 0.0001);
    }
}
