package com.example.kassasystem;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class MakePaymentController {
    @FXML
    public TextField priceField;
    @FXML
    public TextField cashField;
    @FXML
    public Button makePaymentButton;
    @FXML
    public Label labelSum;

    private CashierInterfaceController controller; // Make it private

    // Method to set the controller reference
    public void setController(CashierInterfaceController controller) {
        this.controller = controller;
    }

    // Handle the payment when the button is pressed
    public void handlePayment(ActionEvent event) {
        try {
            // Read the value from cashField
            String cashInput = cashField.getText();
            double cashAmount = Double.parseDouble(cashInput); // Convert the string to double

            // Ensure controller is not null
            if (controller != null) {
                double CashtoPay = cashAmount - controller.getTotalsum();
                System.out.println(controller.getTotalsum());

                // Update the label to show the sum from cashField
                labelSum.setText("Cash Amount to return: " + CashtoPay);
            } else {
                labelSum.setText("Controller is not set.");
            }
        } catch (NumberFormatException e) {
            // Handle the case where input is not a valid number
            labelSum.setText("Invalid cash amount. Please enter a valid number.");
        }
    }
}
