package com.example.kassasystem;

import Bonus.ReadBonus;
import Marketing.CustomerPurchase;
import Marketing.MarketingAnalytics;
import Marketing.PopularityData;
import Sale.ProductPopularity;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * Controller for displaying popular products and customer purchase history for the Marketing Analysis UI.
 */
public class MarketingAnalysisController {
    private final MarketingAnalytics analytics = new MarketingAnalytics();
    private final ReadBonus readBonus = new ReadBonus();

    // UI elements for user input and data display
    @FXML
    private DatePicker startDatePicker;
    @FXML
    private DatePicker endDatePicker;
    @FXML
    private RadioButton regularCustomerRadioButton;
    @FXML
    private RadioButton bonusCustomerRadioButton;
    @FXML
    private TextField ageFilterField;
    @FXML
    private ComboBox<String> sexFilterComboBox;
    @FXML
    private VBox bonusCustomerFilters;
    @FXML
    private TableView<ProductPopularity> popularProductsTable;
    @FXML
    private TableColumn<ProductPopularity, Integer> quantitySoldColumn;
    @FXML
    private TableColumn<ProductPopularity, String> popularityMostColumn;
    @FXML
    private TableColumn<ProductPopularity, String> popularityLeastColumn;
    @FXML
    private TextField bonusCustomerIdField;
    @FXML
    private TableView<CustomerPurchase> bonusCustomerPurchaseTable;
    @FXML
    private TableColumn<CustomerPurchase, String> purchasedProductNameColumn;
    @FXML
    private TableColumn<CustomerPurchase, LocalDate> purchasedDateColumn;
    @FXML
    private Button viewPopularProductsButton;
    @FXML
    private Button viewCustomerPurchaseButton;

    // Initializes the controller by setting up tables, buttons and handlers
    @FXML
    public void initialize() {
        setupTableColumns();
        setupEventHandlers();
        setupCustomerTypeToggle();

        viewPopularProductsButton.setOnAction(event -> displayPopularProducts());
        viewCustomerPurchaseButton.setOnAction(event -> viewCustomerPurchases());

    }

    // Configures data mapping for each table column
    private void setupTableColumns() {
        quantitySoldColumn.setCellValueFactory(new PropertyValueFactory<>("quantitySold"));
        popularityMostColumn.setCellValueFactory(new PropertyValueFactory<>("popularityMost"));
        popularityLeastColumn.setCellValueFactory(new PropertyValueFactory<>("popularityLeast"));
        purchasedProductNameColumn.setCellValueFactory(new PropertyValueFactory<>("productName"));
        purchasedDateColumn.setCellValueFactory(new PropertyValueFactory<>("purchaseDate"));

    }

    // Sets up event handlers for toggling visibility of filters
    private void setupEventHandlers() {
        bonusCustomerRadioButton.setOnAction(event -> {
            boolean isSelected = bonusCustomerRadioButton.isSelected();
            bonusCustomerFilters.setVisible(isSelected);
            bonusCustomerFilters.setManaged(isSelected);
        });

        regularCustomerRadioButton.setOnAction(event -> {
            boolean isSelected = regularCustomerRadioButton.isSelected();
            bonusCustomerFilters.setVisible(!isSelected);
            bonusCustomerFilters.setManaged(!isSelected);
        });
    }

    // Initializes customer type toggle group
    private void setupCustomerTypeToggle() {
        ToggleGroup group = new ToggleGroup();
        regularCustomerRadioButton.setToggleGroup(group);
        bonusCustomerRadioButton.setToggleGroup(group);
        regularCustomerRadioButton.setSelected(true);
    }

    // Displays popular products based on selected filters and date range
    @FXML
    private void displayPopularProducts() {
        LocalDate startDate = startDatePicker.getValue();
        LocalDate endDate = endDatePicker.getValue();

        if (startDate != null && endDate != null) {
            Map<String, PopularityData> popularityData;

            if (bonusCustomerRadioButton.isSelected()) {
                Integer age = null;
                try {
                    if (!ageFilterField.getText().isEmpty()) {
                        age = Integer.parseInt(ageFilterField.getText());
                    }
                } catch (NumberFormatException e) {
                    showAlert("Invalid age entered");
                    return;
                }
                String sex = sexFilterComboBox.getValue();
                popularityData = analytics.getPopularProductsForBonusCustomers(startDate, endDate, age, sex);
            } else {
                popularityData = analytics.getPopularProducts(startDate, endDate);
            }
            updatePopularProductsTable(popularityData);
        }
    }

    // Method for viewing a bonus customers purchase history based on ID
    @FXML
    private void viewCustomerPurchases() {
        String customerId = bonusCustomerIdField.getText();
        if (!customerId.isEmpty()) {
            try {
                List<CustomerPurchase> purchases = analytics.getCustomerPurchaseHistory(customerId);
                bonusCustomerPurchaseTable.setItems(FXCollections.observableArrayList(purchases));
            } catch (IOException e) {
                showAlert("Error retrieving customer purchases");
            }
        }
    }

    // Updates the popular products table with popularity data
    private void updatePopularProductsTable(Map<String, PopularityData> popularityData) {
        ObservableList<ProductPopularity> productPopularityList = FXCollections.observableArrayList();

        popularityData.forEach((product, data) ->
            productPopularityList.add(new ProductPopularity(
                    data.getQuantitySold(),
                    data.getPopularityRank() == 1 ? product : "",
                    data.getPopularityRank() == data.getTotalProducts() ? product : ""
            ))
        );

        popularProductsTable.setItems(productPopularityList);
    }

    // Displays an alert with the given message
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Error");
        alert.setContentText(message);
        alert.showAndWait();
    }
}