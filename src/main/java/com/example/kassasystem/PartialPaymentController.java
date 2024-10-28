package com.example.kassasystem;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.*;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import com.example.kassasystem.CashierInterfaceController;
import Server.input;

// Controller for handling the partial payment logic for the partial payment window
public class PartialPaymentController {

    // Subject to hold the total sum of the transaction
    private TotalSumSubject totalSumSubject;

    // Variable to hold the total sum
    double sum;

    // Variable to hold the principal sum
    double prinsum;

    // Reference to the CashierInterfaceController to handle interactions with the cashier interface
    private CashierInterfaceController cashierInterface;

    // Input handler for cash transactions
    input in = new input();

    // FXML elements for user interaction
    @FXML
    private TextField cashfield; // Field for entering cash payment
    @FXML
    private TextField bonusfield; // Field for entering bonus payment
    @FXML
    public Label remainingAmountLabel; // Label to display the remaining amount
    @FXML
    private Button mpay; // Button to initiate the partial payment

    // Method to set the cashier interface controller
    public void setCashierInterface(CashierInterfaceController cashierInterface) {
        this.cashierInterface = cashierInterface;
    }

    // Method to handle the partial payment logic
    @FXML
    private void handlePartialPayment() {
        // Set action for the mpay button
        mpay.setOnAction(event -> {
            try {
                // Open the cash box for the transaction
                in.OpenCashBox();
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }

            // Get the total sum and the amounts paid in cash and bonus
            double x = sum;
            double paidCash = Double.parseDouble(cashfield.getText());
            double paidBonus = Double.parseDouble(bonusfield.getText());
            double remainingAmount = x - paidCash - paidBonus;

            // Log the remaining amount for debugging purposes
            System.out.println(remainingAmount);

            try {
                // If the remaining amount is less than zero, process credit card payment
                if (remainingAmount < 0) {
                    cashierInterface.handleCreditCardPayment(remainingAmount);
                    setTotalsum(0); // Reset total sum after payment
                    cashfield.clear(); // Clear cash input field
                    bonusfield.clear(); // Clear bonus input field
                    updateTotalLabel(); // Update the label to reflect changes
                    cashierInterface.clearStuf(); // Clear any additional data in the cashier interface
                }
                // Reset the total sum and clear input fields
                setTotalsum(0);
                cashfield.clear();
                bonusfield.clear();
                updateTotalLabel();
                cashierInterface.clearStuf();
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    // Method to set the total sum for the transaction
    public void setTotalsum(double sum) {
        this.sum = sum; // Update the sum variable
        System.out.println("testing " + sum); // Log the updated sum for debugging
        updateTotalLabel(); // Update the label displaying the total amount
    }

    // Method to update the label showing the remaining amount
    private void updateTotalLabel() {
        prinsum = sum; // Update the principal sum variable
        System.out.println("prinsum " + prinsum); // Log the principal sum for debugging
        remainingAmountLabel.setText(String.format("$%.2f", prinsum)); // Format and set the remaining amount in the label
    }
}