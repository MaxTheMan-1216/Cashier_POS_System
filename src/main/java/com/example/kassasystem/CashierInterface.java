package com.example.kassasystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Parent;

public class CashierInterface extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader cashierLoader = new FXMLLoader(getClass().getResource("CashierInterface.fxml"));
        Parent cashierRoot = cashierLoader.load();
        primaryStage.setTitle("Cashier Interface");
        primaryStage.setScene(new Scene(cashierRoot));
        primaryStage.show();

        launchCustomerInterface();
    }

    private void launchCustomerInterface() throws Exception {
        FXMLLoader customerLoader = new FXMLLoader(getClass().getResource("CustomerInterface.fxml"));
        Parent customerRoot = customerLoader.load();

        Stage customerStage = new Stage();
        customerStage.setTitle("Customer Interface");
        customerStage.setScene(new Scene(customerRoot));
        customerStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}