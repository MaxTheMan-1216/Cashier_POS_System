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
        openCashRegisterButton.setOnAction(event -> {
            System.out.println("test");
            try {
                input.read();
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        // Set actions for other buttons here as well
    }


    private void addSelectedItem() {
        // Logic for adding selected item from the ListView
    }

    private void removeItem() {
        // Logic for removing an item
    }

    private void applyDiscount() {
        // Logic for applying a discount
    }

    private void makeCashPayment() {
        // Logic for cash payment
    }

    private void makeCreditCardPayment() {
        // Logic for credit card payment
    }

    private void applyBonusCard() {
        // Logic for applying bonus card
    }

    private void openCashRegisterButton(){
        openCashRegisterButton.setOnAction(event -> {
            System.out.println("test");
            try {
                input.read();
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });}
}