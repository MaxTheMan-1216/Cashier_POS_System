/**
 * The Cashiersystemtest class is a test suite for the CashierInterfaceController,
 * which simulates a cashier system for managing products, quantities, and payments.
 * It uses JUnit5 for testing various methods that handle product management and payment processing.
 *
 * Dependencies:
 * - JUnit5 (org.junit.jupiter)
 * - JavaFX (javafx.collections, javafx.scene.control)
 * - Custom classes (Server.Product, com.example.kassasystem.CashierInterfaceController)
 *
 * Author: Kimmo
 */

package test;

import Server.Product;
import com.example.kassasystem.CashierInterfaceController;
import com.example.kassasystem.TotalSumSubject;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ListView;
import javafx.scene.control.TableView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class Cashiersystemtest {

    private CashierInterfaceController controller;
    private TableView<Product> productTable;
    private ListView<Product> itemListView;
    private Map<Product, Integer> productQuantityMap;

    /**
     * Initializes the controller and UI components before each test.
     * Sets up the product table, item list view, and product quantity map.
     * Assigns these components to the controller to simulate a cashier interface setup.
     */
    @BeforeEach
    void setUp() throws IOException {
        javafx.application.Platform.startup(() -> {});  // Start JavaFX toolkit
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/kassasystem/CashierInterface.fxml"));
        Parent root = loader.load();
        controller = loader.getController();

        productTable = new TableView<>();
        itemListView = new ListView<>();
        productQuantityMap = new HashMap<>();

        // Initialize and set the totalSumSubject
        TotalSumSubject totalSumSubject = new TotalSumSubject();
        controller.totalSumSubject = totalSumSubject;

        // Set controller fields
        controller.ProductTable = productTable;
        controller.itemListView = itemListView;
        controller.productQuantityMap = productQuantityMap;
    }

    /**
     * Tests the ShelfCart method by adding a product to the product table and invoking the method.
     * Verifies if the product is transferred from the product table to the item list view and
     * if the product quantity is updated correctly in the product quantity map.
     */
    @Test
    void testShelfCart() throws IOException, InterruptedException {
        Product product = new Product("12345");
        product.setQuantity(2);
        ObservableList<Product> productItems = FXCollections.observableArrayList(product);
        productTable.setItems(productItems);

        controller.ShelfCart();

        assertEquals(1, itemListView.getItems().size());
        assertTrue(productQuantityMap.containsKey(product));
        assertEquals(2, productQuantityMap.get(product));
    }

    /**
     * Tests the ReShelfCart method by adding a product to the item list view and product quantity map.
     * Invokes the method and checks if the item list view and product quantity map are cleared,
     * and if the product quantity in the original product table is restored.
     */
    @Test
    void testReShelfCart() throws IOException, InterruptedException {
        Product product = new Product("12345");
        product.setQuantity(2);
        productQuantityMap.put(product, 2);
        itemListView.getItems().add(product);

        controller.ReShelfCart();

        assertTrue(itemListView.getItems().isEmpty());
        assertTrue(productQuantityMap.isEmpty());
        assertEquals(2, product.getQuantity());
    }

    /**
     * Tests the AddItems method by adding a product with a specific barcode to the product table.
     * Verifies that the method updates the product quantity by incrementing it by 1.
     */
    @Test
    void testAddItems() throws IOException, InterruptedException {
        Product product = new Product("12345");
        product.setQuantity(1);
        productTable.getItems().add(product);

        controller.AddItems("12345");

        assertEquals(1, productTable.getItems().size());
        assertEquals(2, product.getQuantity());
    }

    /**
     * Tests the AddBack method by adding a product to the product table and invoking the method.
     * Verifies that the method increments the quantity of the product by 1 in the product table.
     */
    @Test
    void testAddBack() throws IOException, InterruptedException {
        Product product = new Product("12345");
        product.setQuantity(1);
        productTable.getItems().add(product);

        controller.AddBack(product);

        assertEquals(1, productTable.getItems().size());
        assertEquals(2, product.getQuantity());
    }

    /**
     * Tests the handleRemoveItem method by selecting a product in the product table and invoking the method.
     * Verifies that the selected product is removed from the product table.
     */
    @Test
    void testHandleRemoveItem() throws IOException, InterruptedException {
        Product product = new Product("12345");
        product.setQuantity(1);
        productTable.getItems().add(product);
        productTable.getSelectionModel().select(product);

        controller.handleRemoveItem();

        assertTrue(productTable.getItems().isEmpty());
    }

    /**
     * Tests the handleCashPayment method by setting a total sum and invoking the method.
     * Verifies that the total sum is reset to zero and that the product table and item list view are cleared.
     */
    @Test
    void testHandleCashPayment() {
        controller.setTotalsum(100.0);
        controller.handleCashPayment();

        assertEquals(0.0, controller.getTotalsum());
        assertTrue(productTable.getItems().isEmpty());
        assertTrue(itemListView.getItems().isEmpty());
    }

    /**
     * Tests the handleCreditCardPayment method by setting a total sum and invoking the method.
     * Verifies that the method updates the status text to indicate a successful payment.
     */
    @Test
    void testHandleCreditCardPayment() throws IOException, InterruptedException {
        controller.setTotalsum(50.0);
        controller.handleCreditCardPayment(50.0);

        assertEquals("Payment accepted", controller.status.getText());
    }

    /**
     * Tests the handleApplyBonusCard method by setting a total sum and invoking the method.
     * Verifies that the method applies a discount to the total sum, reducing it below the original amount.
     */
    @Test
    void testHandleApplyBonusCard() throws IOException, InterruptedException {
        controller.setTotalsum(100.0);
        controller.handleApplyBonusCard();

        assertTrue(controller.getTotalsum() < 100.0);
    }

    /**
     * Tests the statusCheck method by setting a status message and verifying if it updates the status text correctly.
     */
    @Test
    void testStatusCheck() {
        controller.statusCheck("Test Status");

        assertEquals("Test Status", controller.status.getText());
    }

    /**
     * Tests the recalculateTotalSum method by adding a product with a price and quantity to the product table.
     * Verifies that the method correctly calculates and updates the total sum based on the product price and quantity.
     */
    @Test
    void testRecalculateTotalSum() throws IOException, InterruptedException {
        Product product = new Product("12345");
        product.setPrice("20.0");
        product.setQuantity(2);
        productTable.getItems().add(product);

        controller.recalculateTotalSum();

        assertEquals(40.0, controller.getTotalsum());
    }
}
