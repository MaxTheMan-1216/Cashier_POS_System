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
public class PartialPaymentController{

    private TotalSumSubject totalSumSubject;
    double sum;
    double prinsum;
    private CashierInterfaceController cashierInterface;

    input in = new input();
    @FXML
    private TextField cashfield;
    @FXML
    private TextField bonusfield;
    @FXML
    public Label remainingAmountLabel;
    @FXML
    private Button mpay;

    // Sets the reference to the CashierInterfaceController
    public void setCashierInterface(CashierInterfaceController cashierInterface) {
        this.cashierInterface = cashierInterface;
    }

    // Handles the partial payment process for mpay button
    @FXML
    private void handlePartialPayment() {
        try {
            mpay.setOnAction(event -> {
                try {
                    in.OpenCashBox();
                } catch (IOException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
                double x = sum;
                double paidCash = Double.parseDouble(cashfield.getText());
                double paidBonus = Double.parseDouble(bonusfield.getText());
                double remainingAmount = x-paidCash-paidBonus;

                System.out.println(remainingAmount);
                try {
                    if(remainingAmount<0){
                        cashierInterface.handleCreditCardPayment(remainingAmount);
                        setTotalsum(0);
                        cashfield.clear();
                        bonusfield.clear();
                        updateTotalLabel();
                        cashierInterface.clearStuf();
                    }
                    setTotalsum(0);
                    cashfield.clear();
                    bonusfield.clear();
                    updateTotalLabel();
                    cashierInterface.clearStuf();
                } catch (IOException | InterruptedException e) {
                    throw new RuntimeException(e);
                }

            });

        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }
    }

    // Sets the total sum that needs to be paid and updates the label
    public void setTotalsum(double sum) {
        this.sum = sum;
        System.out.println("testing "+sum);
        updateTotalLabel();
    }

    // Updates the label displaying the remaining amount to be paid
    private void updateTotalLabel() {
        prinsum = sum;
        System.out.println("prinsum "+prinsum);
        remainingAmountLabel.setText(String.format("$%.2f", prinsum));
    }

}