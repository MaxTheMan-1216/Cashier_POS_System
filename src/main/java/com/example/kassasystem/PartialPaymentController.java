package com.example.kassasystem;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

// Controller for handling the partial payment logic for the partial payment window
public class PartialPaymentController {
    @FXML
    private TextField totalAmountField;
    @FXML
    private TextField partialPaymentField;
    @FXML
    private Label remainingAmountLabel;

    @FXML
    private void handlePartialPayment() {
        try {
            double totalAmount = Double.parseDouble(totalAmountField.getText());
            double partialPayment = Double.parseDouble(partialPaymentField.getText());

            if (partialPayment > totalAmount) {
                remainingAmountLabel.setText("Error: Partial payment amount exceeds total amount");
            } else {
                double remainingAmount = totalAmount - partialPayment;
                remainingAmountLabel.setText(String.format("Remaining Amount: %.2f" + "€", remainingAmount));
            }
        } catch (NumberFormatException e) {
            remainingAmountLabel.setText("Error: Partial payment amount not valid");
        }
    }
}
