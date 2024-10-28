package com.example.kassasystem;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import static java.lang.Double.parseDouble;

/**
 * Controller class responsible for handling discount input and application in the cashier system.
 */
public class DiscountController {

    /**
     * Stores the discount value applied to the total sum.
     */
    public double sum = 0.0;

    /**
     * TextField for entering the discount percentage or amount.
     */
    @FXML
    public TextField input;

    /**
     * Button to apply the entered discount.
     */
    @FXML
    public Button apply;

    /**
     * Initializes the controller, setting up event handling for the apply discount button.
     */
    @FXML
    public void initialize() {
        applyDiscountButton();
    }

    /**
     * Retrieves the discount amount from the input field.
     * Converts the input text to a double representing the discount value.
     *
     * @return the parsed discount amount as a double; 0.0 if input is null or empty.
     */
    public double getDiscount() {
        if (input != null && !input.getText().isEmpty()) {
            try {
                sum = parseDouble(input.getText());
                System.out.println("Discount applied: " + sum);
                return sum;
            } catch (NumberFormatException e) {
                System.out.println("Invalid discount input: " + input.getText());
                return 0.0;
            }
        } else {
            System.out.println("Input field is empty or null");
            return 0.0;
        }
    }

    /**
     * Sets up the action for the apply discount button to retrieve and apply discount.
     */
    public void applyDiscountButton() {
        apply.setOnAction(event -> {
            getDiscount();
        });
    }
}
