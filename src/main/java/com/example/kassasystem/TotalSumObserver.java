package com.example.kassasystem;

import Server.Product;
import javafx.scene.control.ListView;
import javafx.scene.control.TableView;

import java.util.ArrayList;

// Observer interface
public interface TotalSumObserver {
    // This method is called whenever the observable (TotalSumSubject) notifies its observers
    void updateTotalSum(double totalSum);
    void updateProductList(TableView<Product> productList);
    void updateTextField(String text);
}