package com.example.kassasystem;

import Server.Product;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class CustomerInterfaceController implements TotalSumObserver, Initializable {

    public Label messageLabel;
    @FXML
    private TextArea statusField;
    @FXML
    private TableView<Product> itemsTable;  // Use generics for type safety
    @FXML
    private Label totalLabel;
    @FXML private TableColumn<Product, String> ProductField;
    @FXML private TableColumn<Product, Integer> ProductQuantityField;
    @FXML private TableColumn<Product, String> ProductPriceField;

    private double sum;  // Change to double for better handling
    private TotalSumSubject totalSumSubject;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ProductField.setCellValueFactory(new PropertyValueFactory<>("productName"));
        ProductPriceField.setCellValueFactory(new PropertyValueFactory<>("price"));
        ProductQuantityField.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        sum = 0.00;
        updateTotalLabel();
    }

    public void setSubject(TotalSumSubject subject) {
        this.totalSumSubject = subject;
        if (this.totalSumSubject != null) {
            this.totalSumSubject.addObserver(this);  // Register as an observer to receive updates
        }
    }
    @Override
    public void updateTotalSum(double totalSum) {
        this.sum = totalSum;  // Update the sum
        updateTotalLabel();   // Update the label
    }



    @Override
    public void updateProductList(TableView<Product> talbe) {
        itemsTable.setItems(talbe.getItems());
        itemsTable.refresh();
    }

    @Override
    public void updateTextField(String s){
        statusField.setText(s);
    }

    private void updateTotalLabel() {
        if (totalLabel != null) {
            totalLabel.setText(String.format("$%.2f", sum));
        }
    }

}
