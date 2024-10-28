package com.example.kassasystem;

import Sale.ProductManager;
import Sale.SaleAnalytics;
import Server.Product;
import Server.SearchByKeyWord;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Map;

public class SalesManagementController {

    @FXML
    private TextField productIdField;
    @FXML
    private TextField newPriceField;
    @FXML
    private Label updatePriceMessage;
    @FXML
    private TextField offerProductIdField;
    @FXML
    private TextField offerPriceField;
    @FXML
    private DatePicker offerStartDatePicker;
    @FXML
    private DatePicker offerEndDatePicker;
    @FXML
    private CheckBox regularCustomerChekBox;
    @FXML
    private CheckBox bonusCustomerChekBox;
    @FXML
    private Button createOfferButton;
    @FXML
    private Button updatePrice;
    @FXML
    private Label updateSpecialOffersMessage;
    @FXML
    private DatePicker salesReportDatePicker;
    @FXML
    private Button generateReportButton;
    @FXML
    private TableView<Product> salesReportTableView;
    @FXML
    private TableColumn<Product, String> productColumn;
    @FXML
    private TableColumn<Product, Integer> quantityColumn;
    @FXML
    private TableColumn<Product, LocalDate> dateColumn;
    @FXML
    private Label updateSalesReportMessage;

    private SearchByKeyWord search = new SearchByKeyWord();
    private ProductManager manager = new ProductManager("C:/Users/weste/project-pvp24-grupp__1-4/Produktpriser.txt");
    private SaleAnalytics analytics = new SaleAnalytics();

    @FXML
    public void initialize() {
        handleUpdatePrice();
        handleCreateOffer();
        handleGenerateReport();
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        productColumn.setCellValueFactory(new PropertyValueFactory<>("productName"));
        quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
    }

    @FXML
    private void handleUpdatePrice() {
        updatePrice.setOnAction(event -> {
            String productId = productIdField.getText();
            String newPriceStr = newPriceField.getText();

            try {
                double newPrice = Double.parseDouble(newPriceStr);
                manager.updatePriceByBarcode(productId, newPrice);
                updatePriceMessage.setText("Price updated successfully.");
            } catch (NumberFormatException e) {
                updatePriceMessage.setText("Invalid price format.");
            }
        });
    }

    @FXML
    private void handleCreateOffer() {
        createOfferButton.setOnAction(event -> {
            String productId = offerProductIdField.getText();
            String offerPriceStr = offerPriceField.getText();
            LocalDate startDate = offerStartDatePicker.getValue();
            LocalDate endDate = offerEndDatePicker.getValue();
            boolean isRegularCustomer = regularCustomerChekBox.isSelected();
            boolean isBonusCustomer = bonusCustomerChekBox.isSelected();

            try {
                double offerPrice = Double.parseDouble(offerPriceStr);
                if (isBonusCustomer) {
                    manager.addSpecialOffer(productId, offerPrice, startDate, endDate, true);
                } else {
                    manager.addSpecialOffer(productId, offerPrice, startDate, endDate, false);
                }

                updateSpecialOffersMessage.setText("Special offer created successfully.");
            } catch (NumberFormatException e) {
                updateSpecialOffersMessage.setText("Invalid offer price format.");
            }
        });
    }

    @FXML
    private void handleGenerateReport() {
        generateReportButton.setOnAction(event -> {
            LocalDate selectedDate = salesReportDatePicker.getValue();
            Map<String, Integer> soldItems = analytics.getSoldItemsByDate(selectedDate);

            if (soldItems != null) {
                // Create an ObservableList to hold the products and their quantities
                ObservableList<Product> salesData = FXCollections.observableArrayList();

                // For each entry in the soldItems map, create a Product object using the barcode
                for (Map.Entry<String, Integer> entry : soldItems.entrySet()) {
                    try {

                        Integer quantitySold = entry.getValue();

                        try {
                            Product product = search.findProductByKeyWord(entry.getKey());  // Create product by barcode
                            product.setQuantity(quantitySold);  // Set quantity for the report
                            salesData.add(product);  // Add product to the sales data list
                        } catch (IOException | InterruptedException e) {
                            e.printStackTrace();
                        }
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }

                    // Set the items in the salesReportTableView
                    salesReportTableView.setItems(salesData);

                    // Set a success message
                    updateSalesReportMessage.setText("Sales report generated successfully.");
                }
            } else {
                // If soldItems is null, display a message indicating no data
                updateSalesReportMessage.setText("No sales data found for the selected date.");
            }
        });
    }
}
