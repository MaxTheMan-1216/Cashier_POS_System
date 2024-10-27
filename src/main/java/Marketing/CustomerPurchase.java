package Marketing;

import java.time.LocalDate;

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
