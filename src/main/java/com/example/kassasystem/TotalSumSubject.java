package com.example.kassasystem;

import Server.Product;
import javafx.scene.control.TableView;

import java.util.ArrayList;
import java.util.List;

// Subject class that manages observers and notifies them of changes in the total sum and related data
public class TotalSumSubject {
    // List to hold registered observers
    private final List<TotalSumObserver> observers = new ArrayList<>();
    // The current total sum
    private double totalSum = 0.0;
    // TableView to hold product data
    private TableView<Product> t;
    // String to hold status messages
    private String string;

    /**
     * Adds an observer to the list of observers.
     *
     * @param observer The observer to be added.
     */
    public void addObserver(TotalSumObserver observer) {
        if (observer != null) {
            observers.add(observer); // Add the observer to the list
            System.out.println("Observer added: " + observer);
        } else {
            System.out.println("Cannot add null observer"); // Handle null observer case
        }
    }

    /**
     * Removes an observer from the list of observers.
     *
     * @param observer The observer to be removed.
     */
    public void removeObserver(TotalSumObserver observer) {
        if (observers.remove(observer)) {
            System.out.println("Observer removed: " + observer); // Confirm removal
        } else {
            System.out.println("Observer not found: " + observer); // Handle case where observer is not found
        }
    }

    /**
     * Sets the total sum and notifies all registered observers of the change.
     *
     * @param totalSum The new total sum to be set.
     */
    public void setTotalSum(double totalSum) {
        this.totalSum = totalSum; // Update the total sum
        notifyObservers(); // Notify observers of the change
    }

    /**
     * Retrieves the current total sum.
     *
     * @return The current total sum.
     */
    public double getTotalSum() {
        return totalSum; // Return the total sum
    }

    /**
     * Updates the status message and notifies observers of the change.
     *
     * @param status The new status message.
     */
    public void updateTextFieldStatus(String status) {
        this.string = status; // Update the status message
        notifyObservers(); // Notify observers of the change
    }

    /**
     * Updates the TableView containing product data and notifies observers of the change.
     *
     * @param table The new TableView of products.
     */
    public void updateTable(TableView<Product> table) {
        this.t = table; // Update the TableView
        notifyObservers(); // Notify observers of the change
    }

    /**
     * Notifies all registered observers of changes in total sum, product list, and status message.
     */
    public void notifyObservers() {
        for (TotalSumObserver observer : observers) {
            System.out.println("Notifying observer: " + observer); // Log the notification
            observer.updateTotalSum(totalSum); // Notify observer of the total sum change
            observer.updateProductList(t); // Notify observer of the product list change
            observer.updateTextField(string); // Notify observer of the status message change
        }
    }
}