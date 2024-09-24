package com.example.kassasystem;

import Server.Product;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

import Server.input;
import javafx.scene.control.cell.PropertyValueFactory;

// Controller class for the Cashier Interface, Handles user interactions and business logic for the cashier system.
public class CashierInterfaceController {
    // FXML annotated fields - these will be injected by the FXMLLoader
    Double totalsum = 0.0;
    @FXML private Button openCashRegisterButton;
    @FXML private Button addItemButton;
    @FXML private Button addSelectedItemButton;
    @FXML private Button removeItemButton;
    @FXML private Button applyDiscountButton;
    @FXML private TextField itemInputField;
    @FXML private MenuButton paymentMenuButton;
    @FXML private ListView<String> itemListView;
    @FXML private TextField BarcodeTextField;
    @FXML private TableView<Product> Product;
    @FXML private TableColumn ProductTextField;
    @FXML private TableColumn ProductQuantity;
    @FXML private TableColumn ProductPrice;
    @FXML private TableColumn ProductVat;


    // Initializes the controller class
    @FXML
    public void initialize() {
        ProductTextField.setCellValueFactory(new PropertyValueFactory<>("productName"));
        ProductPrice.setCellValueFactory(new PropertyValueFactory<>("Price"));
        ProductQuantity.setCellValueFactory(new PropertyValueFactory<>("Quantity"));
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
            try {
                String barcode = BarcodeTextField.getText();
                Product newProduct = new Product(barcode); // Fetches product info based on the barcode

                boolean productExists = false;

                for (Product product : Product.getItems()) {
                    if (product.getBarcode().equals(newProduct.getBarcode())) {
                        product.setQuantity(product.getQuantity() + 1);
                        productExists = true;
                        totalsum += newProduct.getQuantity()*Double.parseDouble(newProduct.getPrice());
                        break;
                    }
                }

                if (!productExists) {
                    newProduct.setQuantity(1); // Set initial quantity to 1
                    Product.getItems().add(newProduct);
                    totalsum += newProduct.getQuantity()*Double.parseDouble(newProduct.getPrice());
                }

                Product.refresh();

                System.out.println("Sum total: "+totalsum);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }


    private void handleRemoveItem() {
        // Implementation needed
        removeItemButton.setOnAction(event -> {
            if(Product.getSelectionModel().getSelectedItem() != null) {
                if (Product.getSelectionModel().getSelectedItem().getQuantity() > 1) {
                    Product.getSelectionModel().getSelectedItem().setQuantity(Product.getSelectionModel().getSelectedItem().getQuantity() - 1);
                } else {
                    Product.getItems().remove(Product.getSelectionModel().getSelectedItem());
                }
                Product.refresh();
                totalsum = totalsum- Double.parseDouble(Product.getSelectionModel().getSelectedItem().getPrice());
                System.out.println("Sum total: "+totalsum);
            }
            else{
                System.out.println("Product not selected");
            }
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


