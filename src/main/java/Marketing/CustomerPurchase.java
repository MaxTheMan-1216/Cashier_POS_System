package Marketing;

import java.time.LocalDate;

/**
 * Represents a customer's product purchase, storing the product name and date of purchase
 */
public class CustomerPurchase {
    private final String productName;
    private final LocalDate purchaseDate;

    public CustomerPurchase(String productName, LocalDate purchaseDate) {
        this.productName = productName;
        this.purchaseDate = purchaseDate;
    }

    public String getProductName() {
        return productName;
    }

    public LocalDate getPurchaseDate() {
        return purchaseDate;
    }
}
