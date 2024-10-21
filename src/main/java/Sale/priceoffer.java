package Sale;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class priceoffer{
    private String productName;
    private double discountPercentage;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean isForBonusCustomers;

    // Constructor
    public priceoffer(String productName, double discountPercentage, LocalDate startDate, LocalDate endDate, boolean isForBonusCustomers) {
        this.productName = productName;
        this.discountPercentage = discountPercentage;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isForBonusCustomers = isForBonusCustomers;
    }

    // Method to display offer details
    public String displayOffer() {
        return "Special Offer on " + productName + ": " +
                discountPercentage + "% off from " +
                startDate + " to " + endDate +
                (isForBonusCustomers ? " (Bonus customers only)" : " (All customers)");
    }

    // Additional getters and setters can be added as needed
}
