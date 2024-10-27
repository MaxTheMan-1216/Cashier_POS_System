package com.example.kassasystem;

import Marketing.MarketingAnalytics;
import Sale.ProductPopularity;
import Sale.SaleAnalytics;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Button;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.Map;

public class MarketingAnalysisController {
    private MarketingAnalytics analytics = new MarketingAnalytics();
    private SaleAnalytics sale = new SaleAnalytics();

    @FXML
    private DatePicker startDatePicker;
    @FXML
    private DatePicker endDatePicker;
    @FXML
    private RadioButton regularCustomerRadioButton;
    @FXML
    private RadioButton bonusCustomerRadioButton;
    @FXML
    private TableView<ProductPopularity> popularProductsTable;
    @FXML
    private TableColumn<ProductPopularity, Integer> quantitySoldColumn;
    @FXML
    private TableColumn<ProductPopularity, String> popularityMostColumn;
    @FXML
    private TableColumn<ProductPopularity, String> popularityLeastColumn;
    @FXML
    private Button viewPopularProductsButton;

    @FXML
    public void initialize() {
        // Set up table column bindings
        quantitySoldColumn.setCellValueFactory(new PropertyValueFactory<>("quantitySold"));
        popularityMostColumn.setCellValueFactory(new PropertyValueFactory<>("popularityMost"));
        popularityLeastColumn.setCellValueFactory(new PropertyValueFactory<>("popularityLeast"));

        // Set the action for the button
        viewPopularProductsButton.setOnAction(event -> displayPopularProducts());
    }

    private void displayPopularProducts() {
        LocalDate startDate = startDatePicker.getValue();
        LocalDate endDate = endDatePicker.getValue();

        if (startDate != null && endDate != null) {
            //Map<String, Integer> mostPopularProducts = analytics.getMostPopularProduct(startDate, endDate);
            //Map<String, Integer> leastPopularProducts = analytics.getLeastPopularProduct(startDate, endDate);
            String leastPopularProducts= sale.getLeastSoldItem(startDate,endDate);
            String mostPopularProducts= sale.getMostSoldItem(startDate,endDate);
            //updatePopularProductsTable(mostPopularProducts, leastPopularProducts);
        }
    }

    private void updatePopularProductsTable(Map<String, Integer> mostPopular, Map<String, Integer> leastPopular) {
        ObservableList<ProductPopularity> productPopularityList = FXCollections.observableArrayList();

        for (Map.Entry<String, Integer> entry : mostPopular.entrySet()) {
            String productName = entry.getKey();
            Integer quantitySold = entry.getValue();
            Integer leastQuantity = leastPopular.getOrDefault(productName, 0);
            productPopularityList.add(new ProductPopularity(quantitySold, productName, leastQuantity));
        }

        popularProductsTable.setItems(productPopularityList);
        popularProductsTable.refresh();
    }

    /*private void updatePopularProductsTable(String mostPopular, String leastPopular) {
        ObservableList<ProductPopularity> productPopularityList = FXCollections.observableArrayList();

        // Assuming you have some way to get the quantity sold for the most and least popular products
        Integer mostPopularQuantity = getQuantitySoldForProduct(mostPopular);
        Integer leastPopularQuantity = getQuantitySoldForProduct(leastPopular);

        // Add the products to the list
        productPopularityList.add(new ProductPopularity(mostPopular, mostPopularQuantity, leastPopular, leastPopularQuantity));

        popularProductsTable.setItems(productPopularityList);
        popularProductsTable.refresh();
    }

    */
}
