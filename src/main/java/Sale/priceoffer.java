package Sale;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class priceoffer{
    private String productName;
    private double newPrice;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean isForBonusCustomers;
    private ProductManager manage = new ProductManager("C:/Users/Ebbe Westerberg/project-pvp24-grupp__1-4/PVP_Project_1/Produktpriser.txt");

    // Constructor
    public priceoffer(String productName, double newPrice, LocalDate startDate, LocalDate endDate, boolean isForBonusCustomers) {
        this.productName = productName;
        this.newPrice = newPrice;
        this.startDate = startDate;
        this.endDate = endDate;
        this.isForBonusCustomers = isForBonusCustomers;
        updatePriceOffer();
    }

    // Method to display offer details
    public void updatePriceOffer(){
        manage.updatePriceByBarcode(productName,newPrice);
    }

    public String displayOffer() {
        return "Special Offer on " + productName + ": " +
                newPrice + "% off from " +
                startDate + " to " + endDate +
                (isForBonusCustomers ? " (Bonus customers only)" : " (All customers)");
    }

    // Additional getters and setters can be added as needed
}
