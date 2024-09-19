package com.example.kassasystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Parent;

public class CashierInterface extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("CashierInterface.fxml"));
        primaryStage.setTitle("Cashier Interface");
        primaryStage.setScene(new Scene(root, 1024, 560));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}