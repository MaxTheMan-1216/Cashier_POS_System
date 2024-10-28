package com.example.kassasystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * Controller class for handling cash payments in the cashier system.
 * Manages user input for cash payments and calculates any cash amount to return.
 */
public class MakePaymentController {

    /**
     * TextField to display or input the total price to be paid.
     */
    @FXML
    public TextField priceField;

    /**
     * TextField for entering the cash amount provided by the customer.
     */
    @FXML
    public TextField cashField;

    /**
     * Button to trigger the payment process.
     */
    @FXML
    public Button makePaymentButton;

    /**
     * Label to display the cash amount to return or any error messages.
     */
    @FXML
    public Label labelSum;

    /**
     * Reference to the main controller handling the cashier interface, used to retrieve the total amount.
     */
    private CashierInterfaceController controller;

    /**
     * Sets a reference to the main {@link CashierInterfaceController} to access the total payment amount.
     *
     * @param controller the main cashier interface controller instance.
     */
    public void setController(CashierInterfaceController controller) {
        this.controller = controller;
    }

    /**
     * Handles the payment process when the payment button is clicked.
     * Calculates the cash amount to return if payment is sufficient; otherwise, shows error messages.
     *
     * @param event the action event triggered by clicking the makePaymentButton.
     */
    @FXML
    public void handlePayment(ActionEvent event) {
        try {
            // Get the cash input from the cash field
            String cashInput = cashField.getText();
            double cashAmount = Double.parseDouble(cashInput); // Convert cash input to a double

            // Ensure the controller is set
            if (controller != null) {
                double totalSum = controller.getTotalsum(); // Retrieve the total sum from the cashier interface
                double cashToReturn = cashAmount - totalSum; // Calculate the amount to return

                // Update the label based on the cash provided
                if (cashToReturn >= 0) {
                    labelSum.setText(String.format("Cash Amount to return: $%.2f", cashToReturn));
                    System.out.println("Total payment amount: " + totalSum);
                } else {
                    labelSum.setText("Insufficient cash amount. Please enter a higher amount.");
                }
            } else {
                labelSum.setText("Controller is not set.");
            }
        } catch (NumberFormatException e) {
            // Handle invalid input in cashField
            labelSum.setText("Invalid cash amount. Please enter a valid number.");
        }
    }
}
