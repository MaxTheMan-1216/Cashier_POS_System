package com.example.kassasystem;

import Server.input;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;

// Controller for handling the partial payment logic for the partial payment window
public class PartialPaymentController {

    // Subject to hold the total sum of the transaction
    private TotalSumSubject totalSumSubject;

    // Variable to hold the total sum
    private double sum;

    // Variable to hold the principal sum
    private double prinsum;

    // Reference to the CashierInterfaceController to handle interactions with the cashier interface
    private CashierInterfaceController cashierInterface;

    // Input handler for cash transactions
    private input in = new input();

    // FXML elements for user interaction
    @FXML
    private TextField cashfield; // Field for entering cash payment
    @FXML
    private TextField bonusfield; // Field for entering bonus payment
    @FXML
    public Label remainingAmountLabel; // Label to display the remaining amount
    @FXML
    private Button mpay; // Button to initiate the partial payment

    // Sets the reference to the CashierInterfaceController
    public void setCashierInterface(CashierInterfaceController cashierInterface) {
        this.cashierInterface = cashierInterface;
    }

    // Handles the partial payment process for mpay button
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
            double paidCash = Double.parseDouble(cashfield.getText());
            double paidBonus = Double.parseDouble(bonusfield.getText());
            double remainingAmount = sum - paidCash - paidBonus;

            // Log the remaining amount for debugging purposes
            System.out.println(remainingAmount);

            try {
                // If the remaining amount is less than zero, process credit card payment
                if (remainingAmount < 0) {
                    cashierInterface.handleCreditCardPayment(remainingAmount);
                    setTotalsum(0); // Reset total sum after payment
                }

                // Clear input fields and update the label to reflect changes
                cashfield.clear();
                bonusfield.clear();
                updateTotalLabel();
                cashierInterface.clearStuf(); // Clear any additional data in the cashier interface
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    // Sets the total sum that needs to be paid and updates the label
    public void setTotalsum(double sum) {
        this.sum = sum; // Update the sum variable
        System.out.println("Updated total sum: " + sum); // Log the updated sum for debugging
        updateTotalLabel(); // Update the label displaying the total amount
    }

    // Updates the label displaying the remaining amount to be paid
    private void updateTotalLabel() {
        prinsum = sum; // Update the principal sum variable
        System.out.println("Principal sum: " + prinsum); // Log the principal sum for debugging
        remainingAmountLabel.setText(String.format("$%.2f", prinsum)); // Format and set the remaining amount in the label
    }
}