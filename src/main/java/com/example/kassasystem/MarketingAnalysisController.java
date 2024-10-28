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
 * Controller for the Marketing Analysis UI, providing functionality to display popular products
 * and view customer purchase histories based on specified filters.
 */
public class MarketingAnalysisController {

    // Instances of analytics classes
    private final MarketingAnalytics analytics = new MarketingAnalytics();
    private final ReadBonus readBonus = new ReadBonus();

    // UI elements for user input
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
    private TextField bonusCustomerIdField;

    // UI elements for displaying data
    @FXML
    private TableView<ProductPopularity> popularProductsTable;
    @FXML
    private TableColumn<ProductPopularity, Integer> quantitySoldColumn;
    @FXML
    private TableColumn<ProductPopularity, String> popularityMostColumn;
    @FXML
    private TableColumn<ProductPopularity, String> popularityLeastColumn;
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

    /**
     * Initializes the controller, setting up the tables, event handlers, and toggle groups for user selections.
     */
    @FXML
    public void initialize() {
        setupTableColumns();
        setupEventHandlers();
        setupCustomerTypeToggle();
        viewPopularProductsButton.setOnAction(event -> displayPopularProducts());
        viewCustomerPurchaseButton.setOnAction(event -> viewCustomerPurchases());
    }

    /**
     * Configures table columns with appropriate data fields for product popularity and purchase history.
     */
    private void setupTableColumns() {
        try {
            quantitySoldColumn.setCellValueFactory(new PropertyValueFactory<>("quantitySold"));
            popularityMostColumn.setCellValueFactory(new PropertyValueFactory<>("popularityMost"));
            popularityLeastColumn.setCellValueFactory(new PropertyValueFactory<>("popularityLeast"));
            purchasedProductNameColumn.setCellValueFactory(new PropertyValueFactory<>("productName"));
            purchasedDateColumn.setCellValueFactory(new PropertyValueFactory<>("purchaseDate"));
        } catch (Exception e) {
            showError("Failed to setup columns", e);
        }
    }

    /**
     * Sets up event handlers to toggle visibility of bonus customer filters based on selected customer type.
     */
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

    /**
     * Initializes the toggle group for customer type, defaulting to regular customers.
     */
    private void setupCustomerTypeToggle() {
        ToggleGroup group = new ToggleGroup();
        regularCustomerRadioButton.setToggleGroup(group);
        bonusCustomerRadioButton.setToggleGroup(group);
        regularCustomerRadioButton.setSelected(true);
    }

    /**
     * Displays popular products filtered by date range and customer type.
     */
    @FXML
    private void displayPopularProducts() {
        try {
            if (!validateDateRange()) {
                return;
            }
            LocalDate startDate = startDatePicker.getValue();
            LocalDate endDate = endDatePicker.getValue();
            Map<String, PopularityData> popularityData;

            if (bonusCustomerRadioButton.isSelected()) {
                Integer age = parseAge();
                if (age == null) {
                    return;
                }
                String sex = sexFilterComboBox.getValue();
                popularityData = analytics.getPopularProductsForBonusCustomers(startDate, endDate, age, sex);
            } else {
                popularityData = analytics.getPopularProducts(startDate, endDate);
            }
            if (popularityData.isEmpty()) {
                showInfo("No data found for the selected criteria");
                return;
            }
            updatePopularProductsTable(popularityData);
        } catch (Exception e) {
            showError("Error displaying popular products", e);
        }
    }

    /**
     * Views the purchase history for a bonus customer based on entered customer ID.
     */
    @FXML
    private void viewCustomerPurchases() {
        try {
            String customerId = bonusCustomerIdField.getText().trim();
            if (!validateCustomerId(customerId)) {
                return;
            }
            List<CustomerPurchase> purchases = analytics.getCustomerPurchaseHistory(customerId);

            if (purchases.isEmpty()) {
                showInfo("No purchase history found for customer ID: " + customerId);
                return;
            }
            bonusCustomerPurchaseTable.setItems(FXCollections.observableList(purchases));
        } catch (IOException e) {
            showError("Error retrieving customer purchases", e);
        } catch (Exception e) {
            showError("Unexpected error retrieving customer purchases", e);
        }
    }

    /**
     * Updates the popular products table with the provided popularity data.
     *
     * @param popularityData a map of product names to their popularity data.
     */
    private void updatePopularProductsTable(Map<String, PopularityData> popularityData) {
        try {
            ObservableList<ProductPopularity> productPopularityList = FXCollections.observableArrayList();
            popularityData.forEach((product, data) ->
                    productPopularityList.add(new ProductPopularity(
                            data.getQuantitySold(),
                            data.getPopularityRank() == 1 ? product : "",
                            data.getPopularityRank() == data.getTotalProducts() ? product : ""
                    ))
            );
            popularProductsTable.setItems(productPopularityList);
        } catch (Exception e) {
            showError("Error updating popular products table", e);
        }
    }

    /**
     * Validates the selected date range, ensuring dates are not in the future and are logically ordered.
     *
     * @return true if the date range is valid, otherwise false.
     */
    private boolean validateDateRange() {
        LocalDate startDate = startDatePicker.getValue();
        LocalDate endDate = endDatePicker.getValue();

        if (startDate == null || endDate == null) {
            showWarning("Please select both start and end dates");
            return false;
        }
        if (endDate.isBefore(startDate)) {
            showWarning("End date must be after start date");
            return false;
        }
        if (startDate.isAfter(LocalDate.now()) || endDate.isAfter(LocalDate.now())) {
            showWarning("Dates cannot be in the future");
            return false;
        }
        return true;
    }

    /**
     * Parses and validates the age filter input.
     *
     * @return the parsed age as an Integer, or null if input is invalid.
     */
    private Integer parseAge() {
        if (ageFilterField.getText().isEmpty()) {
            return null;
        }
        try {
            int age = Integer.parseInt(ageFilterField.getText().trim());
            if (age < 0 || age > 120) {
                showWarning("Please enter a valid age between 0 and 120");
                return null;
            }
            return age;
        } catch (NumberFormatException e) {
            showWarning("Please enter a valid number for age");
            return null;
        }
    }

    /**
     * Validates the entered customer ID format.
     *
     * @param customerId the customer ID to validate.
     * @return true if the ID is valid, otherwise false.
     */
    private boolean validateCustomerId(String customerId) {
        if (customerId.isEmpty()) {
            showWarning("Please enter a customer ID");
            return false;
        }
        if (!customerId.matches("^[A-Za-z0-9-]+$")) {
            showWarning("Invalid customer ID format");
            return false;
        }
        return true;
    }

    /**
     * Displays an error alert with a specified message and exception details.
     *
     * @param message the error message to display.
     * @param e       the exception that triggered the error.
     */
    private void showError(String message, Exception e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(message);
        alert.setContentText(e.getMessage());
        alert.showAndWait();
    }

    private void showWarning(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setContentText(message);
        alert.showAndWait();
    }
}
