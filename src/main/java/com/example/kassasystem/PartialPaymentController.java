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

import Server.input;

// Controller for handling the partial payment logic for the partial payment window
public class PartialPaymentController implements TotalSumObserver {
    private TotalSumSubject totalSumSubject;
    private double sum;
    double prinsum = 0.0;


    input in = new input();
    @FXML
    private TextField cashfield;
    @FXML
    private TextField bonusfield;
    @FXML
    private Label remainingAmountLabel;
    @FXML
    private Button mpay;


    @FXML
    public void initialize() {
        sum = 0.00;
        updateTotalLabel();
    }


    @FXML
    private void handlePartialPayment() {
        try {
            mpay.setOnAction(event -> {
                try {
                    in.OpenCashBox();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                try {
                    double paidCash = Double.parseDouble(cashfield.getText());
                    double paidBonus = Double.parseDouble(bonusfield.getText());
                    double remainingAmount = sum - paidCash-paidBonus;

                    System.out.println(remainingAmount);
                    in.PutPrice(String.valueOf(remainingAmount));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            });

        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateTotalSum(double totalSum) {
        System.out.println("updating shit");
        this.sum = totalSum;
        updateTotalLabel();
    }

    private void updateTotalLabel() {
        prinsum = sum;
        if (remainingAmountLabel != null) {
            remainingAmountLabel.setText(String.format("$%.2f", prinsum));
        }
    }

    public void setSubject(TotalSumSubject subject) {
        System.out.println("Connected");
        this.totalSumSubject = subject;
        if (this.totalSumSubject != null) {
            this.totalSumSubject.addObserver(this);  // Register as an observer to receive updates
        }
    }
}