package com.example.kassasystem;

import Server.Product;
import javafx.scene.control.TableView;

import java.util.ArrayList;
import java.util.List;

public class TotalSumSubject {
    private final List<TotalSumObserver> observers = new ArrayList<>();
    private double totalSum = 0.0;
    private TableView<Product> t;
    private String string;

    public void addObserver(TotalSumObserver observer) {
        if (observer != null) {
            observers.add(observer);
            System.out.println("Observer added: " + observer);
        } else {
            System.out.println("Cannot add null observer");
        }
    }

    public void removeObserver(TotalSumObserver observer) {
        if (observers.remove(observer)) {
            System.out.println("Observer removed: " + observer);
        } else {
            System.out.println("Observer not found: " + observer);
        }
    }

    public void setTotalSum(double totalSum) {
        this.totalSum = totalSum;
        notifyObservers();
    }

    public double getTotalSum() {
        return totalSum;
    }

    public void updateTextFieldStatus(String status){
        this.string = status;
        notifyObservers();
    }

    public void updateTable(TableView<Product> table) {
        this.t = table;
        notifyObservers();
    }

    public void notifyObservers() {
        for (TotalSumObserver observer : observers) {
            System.out.println("Notifying observer: " + observer);
            observer.updateTotalSum(totalSum);
            observer.updateProductList(t);
            observer.updateTextField(string);
        }
    }
}
