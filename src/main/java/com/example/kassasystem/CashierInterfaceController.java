package com.example.kassasystem;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;

import javax.swing.text.html.ListView;
import java.awt.*;
import java.io.IOException;

import Server.input;
public class CashierInterfaceController {

    @FXML
    private Button openCashRegisterButton;

    @FXML
    private Button addItemButton;

    @FXML
    private Button addSelectedItemButton;

    @FXML
    private Button removeItemButton;

    @FXML
    private Button applyDiscountButton;

    @FXML
    private Button cashPaymentButton;

    @FXML
    private Button creditCardPaymentButton;

    @FXML
    private Button applyBonusCardButton;

    @FXML
    private TextField itemInputField;

    @FXML
    private ListView itemListView;


    @FXML
    public void initialize() {
        openCashRegisterButton();
        makeCreditCardPayment();
        // Call each function here to initialize them
    }


    private void addSelectedItem() {

    }

    private void removeItem() {

    }

    private void applyDiscount() {

    }

    private void makeCashPayment() {

    }

    private void makeCreditCardPayment() {

        creditCardPaymentButton.setOnAction(event -> {
            try {
                input.PutPrice("420"); // Currently hardcoded price, needs to be read from somwhere
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
    }

    private void applyBonusCard() {

    }

    private void openCashRegisterButton(){
        openCashRegisterButton.setOnAction(event -> {
            try {
                input.OpenCashBox();
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });}
}