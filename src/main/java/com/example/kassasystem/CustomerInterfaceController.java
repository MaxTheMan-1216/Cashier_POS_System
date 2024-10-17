package com.example.kassasystem;

import Server.Product;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.util.ResourceBundle;

public class CustomerInterfaceController implements TotalSumObserver, Initializable {

    @FXML
    private TableView<Product> itemsTable;  // Use generics for type safety
    @FXML
    private Label totalLabel;
    @FXML private TableColumn<Product, String> ProductTextField;
    @FXML private TableColumn<Product, Integer> ProductQuantity;
    @FXML private TableColumn<Product, String> ProductPrice;

    private double sum;  // Change to double for better handling
    private TotalSumSubject totalSumSubject;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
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

    private void updateTotalLabel() {
        if (totalLabel != null) {
            totalLabel.setText(String.format("$%.2f", sum));
        }
    }

}
