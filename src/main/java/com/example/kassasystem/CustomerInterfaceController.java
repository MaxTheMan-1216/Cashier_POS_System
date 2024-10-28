package com.example.kassasystem;

import Server.Product;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controller class responsible for managing the customer interface in the cashier system.
 * This class implements the TotalSumObserver interface to receive updates on the total sum
 * and updates the UI components accordingly.
 */
public class CustomerInterfaceController implements TotalSumObserver, Initializable {

    // Label to display messages to the user
    public Label messageLabel;

    // TextArea for displaying status messages
    @FXML
    private TextArea statusField;

    // TableView to display the list of products
    @FXML
    private TableView<Product> itemsTable;  // Use generics for type safety

    // Label to display the total sum of the products
    @FXML
    private Label totalLabel;

    // TableColumns for product details
    @FXML
    private TableColumn<Product, String> ProductField; // Column for product names
    @FXML
    private TableColumn<Product, Integer> ProductQuantityField; // Column for product quantities
    @FXML
    private TableColumn<Product, String> ProductPriceField; // Column for product prices

    // Variable to hold the total sum of the products
    private double sum;  // Change to double for better handling

    // Subject to observe for total sum updates
    private TotalSumSubject totalSumSubject;

    /**
     * Initializes the controller. This method is called after the FXML file has been loaded.
     * It sets up the cell value factories for the table columns and initializes the total sum.
     *
     * @param location  The URL location of the FXML file (not used).
     * @param resources The ResourceBundle for localization (not used).
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Set up the cell value factories for the table columns
        ProductField.setCellValueFactory(new PropertyValueFactory<>("productName"));
        ProductPriceField.setCellValueFactory(new PropertyValueFactory<>("price"));
        ProductQuantityField.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        // Initialize the total sum to zero
        sum = 0.00;
        updateTotalLabel(); // Update the total label to reflect the initial sum
    }

    /**
     * Sets the subject to observe for total sum updates.
     * Registers this controller as an observer to receive updates from the subject.
     *
     * @param subject The TotalSumSubject to observe.
     */
    public void setSubject(TotalSumSubject subject) {
        this.totalSumSubject = subject;
        if (this.totalSumSubject != null) {
            this.totalSumSubject.addObserver(this);  // Register as an observer to receive updates
        }
    }

    /**
     * Updates the total sum and refreshes the total label.
     *
     * @param totalSum The new total sum to be displayed.
     */
    @Override
    public void updateTotalSum(double totalSum) {
        this.sum = totalSum;  // Update the sum
        updateTotalLabel();   // Update the label to reflect the new sum
    }

    /**
     * Updates the product list displayed in the items table.
     *
     * @param table The TableView containing the updated list of products.
     */
    @Override
    public void updateProductList(TableView<Product> table) {
        itemsTable.setItems(table.getItems());
        itemsTable.refresh(); // Refresh the table to show the updated list of products
    }

    /**
     * Updates the status text area with the provided string.
     *
     * @param s The string to be displayed in the status field.
     */
    @Override
    public void updateTextField(String s) {
        statusField.setText(s); // Set the text in the status field
    }

    /**
     * Updates the total label to display the current sum formatted as currency.
     */
    private void updateTotalLabel() {
        if (totalLabel != null) {
            totalLabel.setText(String.format("$%.2f", sum)); // Format the sum as currency
        }
    }
}