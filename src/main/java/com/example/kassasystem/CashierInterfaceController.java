package com.example.kassasystem;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import java.io.IOException;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import Server.ProductRequest;
import Server.input;

// Controller class for the Cashier Interface, Handles user interactions and business logic for the cashier system.
public class CashierInterfaceController {

    // FXML annotated fields - these will be injected by the FXMLLoader
    @FXML private Button openCashRegisterButton;
    @FXML private Button addItemButton;
    @FXML private Button addSelectedItemButton;
    @FXML private Button removeItemButton;
    @FXML private Button applyDiscountButton;
    @FXML private TextField itemInputField;
    @FXML private MenuButton paymentMenuButton;
    @FXML private ListView<String> itemListView;

    // Initializes the controller class
    @FXML
    public void initialize() {
        setupOpenCashRegisterButton();
        setupPaymentMenu();
        handleAddItem();
        handleRemoveItem();
    }

    // Sets up the payment menu with different payment options
    private void setupPaymentMenu() {

        paymentMenuButton.getItems().clear();

        MenuItem cashMenuItem = new MenuItem("Cash Payment");
        MenuItem creditCardMenuItem = new MenuItem("Credit Card Payment");
        MenuItem bonusCardMenuItem = new MenuItem("Apply Bonus Card");

        cashMenuItem.setOnAction(event -> handleCashPayment());
        creditCardMenuItem.setOnAction(event -> handleCreditCardPayment());
        bonusCardMenuItem.setOnAction(event -> handleApplyBonusCard());

        paymentMenuButton.getItems().addAll(cashMenuItem, creditCardMenuItem, bonusCardMenuItem);
    }

    // Sets up the open cash register button
    private void setupOpenCashRegisterButton() {
        openCashRegisterButton.setOnAction(event -> {
            try {
                input.OpenCashBox();
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        });
    }

    private void handleAddSelectedItem() {
        // Implementation needed

    }

    private void handleAddItem() {
        addItemButton.setOnAction(event -> {
            try{

                itemListView.getItems().add(ProductRequest.productInfoBarcode("13255"));
            }
            catch (Exception e){
                e.printStackTrace();
            }
        });
    }

    private void handleRemoveItem() {
        // Implementation needed
        removeItemButton.setOnAction(event -> {
            itemListView.getItems().remove(itemListView.getSelectionModel().getSelectedItem());
        });
    }

    private void handleApplyDiscount() {
        // Implementation needed
    }

    // Handles the cash payment process
    public void handleCashPayment() {
        System.out.println("Processing cash payment...");
    }

    // Handles the credit card payment process
    public void handleCreditCardPayment() {
        System.out.println("Processing credit card payment...");
        try {
            input.PutPrice("420");
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Handles bonus cards
    public void handleApplyBonusCard() {
        System.out.println("Applying bonus card...");
    }
}