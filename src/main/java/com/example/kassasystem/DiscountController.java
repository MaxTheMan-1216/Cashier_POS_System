package com.example.kassasystem;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import static java.lang.Double.parseDouble;

public class DiscountController {
    public double sum = 0.0;
    @FXML
    public TextField input;
    @FXML
    public Button apply;

    @FXML
    public void initialize() {
        applyDiscountButton();
    }

    // Retrieves the discount amount from the input field
    public double getDiscount() {
        if (input != null) {
            sum = parseDouble(input.getText());
            System.out.println("Discount applied: " + sum);
            return sum;
        } else {
            System.out.println("Input field is null");
            return 0.0;
        }
    }

    // Sets the action for the apply discount button
    public void applyDiscountButton(){
        apply.setOnAction(event -> {
            getDiscount();
        });
    }

}
