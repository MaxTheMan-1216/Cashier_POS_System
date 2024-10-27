package test;

import Server.Product;
import com.example.kassasystem.CashierInterfaceController;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.ListView;
import javafx.scene.control.TableView;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class Cashiersystemtest {
    private CashierInterfaceController controller;
    private TableView<Product> productTable;
    private ListView<Product> itemListView;
    private Map<Product, Integer> productQuantityMap;

    @BeforeEach
    void setUp() {
        controller = new CashierInterfaceController();
        productTable = new TableView<>();
        itemListView = new ListView<>();
        productQuantityMap = new HashMap<>();

        controller.ProductTable = productTable;
        controller.itemListView = itemListView;
        controller.productQuantityMap = productQuantityMap;
    }

    @Test
    void testShelfCart() throws IOException, InterruptedException {
        Product product = new Product("12345"); // Assuming ProductManager is set up to return a test price and VAT
        product.setQuantity(2);
        ObservableList<Product> productItems = FXCollections.observableArrayList(product);
        productTable.setItems(productItems);

        controller.ShelfCart();

        assertEquals(1, itemListView.getItems().size());
        assertTrue(productQuantityMap.containsKey(product));
        assertEquals(2, productQuantityMap.get(product));
    }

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

    @Test
    void testAddItems() throws IOException, InterruptedException {
        Product product = new Product("12345");
        product.setQuantity(1);
        productTable.getItems().add(product);

        controller.AddItems("12345");

        assertEquals(1, productTable.getItems().size());
        assertEquals(2, product.getQuantity());
    }

    @Test
    void testAddBack() throws IOException, InterruptedException {
        Product product = new Product("12345");
        product.setQuantity(1);
        productTable.getItems().add(product);

        controller.AddBack(product);

        assertEquals(1, productTable.getItems().size());
        assertEquals(2, product.getQuantity());
    }

    @Test
    void testHandleRemoveItem() throws IOException, InterruptedException {
        Product product = new Product("12345");
        product.setQuantity(1);
        productTable.getItems().add(product);
        productTable.getSelectionModel().select(product);

        controller.handleRemoveItem();

        assertTrue(productTable.getItems().isEmpty());
    }

    @Test
    void testHandleCashPayment() {
        controller.setTotalsum(100.0);
        controller.handleCashPayment();

        assertEquals(0.0, controller.getTotalsum());
        assertTrue(productTable.getItems().isEmpty());
        assertTrue(itemListView.getItems().isEmpty());
    }

    @Test
    void testHandleCreditCardPayment() throws IOException, InterruptedException {
        controller.setTotalsum(50.0);
        controller.handleCreditCardPayment(50.0);

        assertEquals("Payment accepted", controller.status.getText());
    }

    @Test
    void testHandleApplyBonusCard() throws IOException, InterruptedException {
        controller.setTotalsum(100.0);
        controller.handleApplyBonusCard();

        assertTrue(controller.getTotalsum() < 100.0);
    }

    @Test
    void testStatusCheck() {
        controller.statusCheck("Test Status");

        assertEquals("Test Status", controller.status.getText());
    }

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
