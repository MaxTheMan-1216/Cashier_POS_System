package com.example.kassasystem;

import Server.Product;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class MarketingAnalysisController {

    // Regular Customer Products Tab
    @FXML
    private DatePicker startDatePicker;
    @FXML
    private DatePicker endDatePicker;
    @FXML
    private Button viewPopularProductsButton;
    @FXML
    private TableView<Product> popularProductsTable;
    @FXML
    private TableColumn<Product, String> productColumn;
    @FXML
    private TableColumn<Product, Integer> salesColumn;

    // Bonus Customer Filters
    @FXML
    private VBox bonusCustomerFilters;
    @FXML
    private TextField ageFilterField;
    @FXML
    private ComboBox<String> sexFilterComboBox;
    @FXML
    private RadioButton regularCustomerRadioButton;
    @FXML
    private RadioButton bonusCustomerRadioButton;
    @FXML
    private ToggleGroup customerTypeGroup;

    @FXML
    public void initialize() {
        bonusCustomerFilters.setVisible(false);
        bonusCustomerFilters.setManaged(false);

        sexFilterComboBox.setItems(FXCollections.observableArrayList("Male", "Female", "Other"));

        regularCustomerRadioButton.setOnAction(event -> {
            bonusCustomerFilters.setVisible(false);
            bonusCustomerFilters.setManaged(false);
        });

        bonusCustomerRadioButton.setOnAction(event -> {
            bonusCustomerFilters.setVisible(true);
            bonusCustomerFilters.setManaged(true);
        });

        viewPopularProductsButton.setOnAction(event -> {});
    }
}
