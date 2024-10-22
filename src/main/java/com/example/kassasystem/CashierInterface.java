package com.example.kassasystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Parent;

public class CashierInterface extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Create the shared TotalSumSubject (observable)
        TotalSumSubject totalSumSubject = new TotalSumSubject();

        // Load Cashier Interface FXML and set up its controller
        FXMLLoader cashierLoader = new FXMLLoader(getClass().getResource("CashierInterface.fxml"));
        Parent cashierRoot = cashierLoader.load();
        CashierInterfaceController cashierController = cashierLoader.getController();
        cashierController.setSubject(totalSumSubject);  // Link the subject to Cashier controller

        // Show Cashier Interface window
        primaryStage.setTitle("Cashier Interface");
        primaryStage.setScene(new Scene(cashierRoot));
        primaryStage.show();

        // Launch the Customer Interface, passing the same subject
        launchCustomerInterface(totalSumSubject);
    }


    // Launch the Customer Interface and pass the same TotalSumSubject
    private void launchCustomerInterface(TotalSumSubject totalSumSubject) throws Exception {
        FXMLLoader customerLoader = new FXMLLoader(getClass().getResource("CustomerInterface.fxml"));
        Parent customerRoot = customerLoader.load();
        CustomerInterfaceController customerController = customerLoader.getController();
        customerController.setSubject(totalSumSubject);  // Link the subject to Customer controller

        // Show Customer Interface window
        Stage customerStage = new Stage();
        customerStage.setTitle("Customer Interface");
        customerStage.setScene(new Scene(customerRoot));
        customerStage.show();
        //launchPPayment(totalSumSubject);
    }

/*
    public void launchPPayment(TotalSumSubject totalSumSubject) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("PartialPayment.fxml"));
        Parent root = loader.load();
        PartialPaymentController controller = loader.getController();
        controller.setSubject(totalSumSubject);
        Stage stage = new Stage();
        stage.setTitle("Partial Payment");
        stage.setScene(new Scene(root));
        stage.show();
    }
*/
    public static void main(String[] args) {
        launch(args);
    }
}
