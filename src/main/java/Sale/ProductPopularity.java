package Sale;

import javafx.beans.property.SimpleIntegerProperty;
public class ProductPopularity {
    private final Integer quantitySold;
    private final String productNameMost;
    private final Integer quantityLeast;

    public ProductPopularity(Integer quantitySold, String productNameMost, Integer quantityLeast) {
        this.quantitySold = quantitySold;
        this.productNameMost = productNameMost;
        this.quantityLeast = quantityLeast;
    }

    public Integer getQuantitySold() {
        return quantitySold;
    }

    public String getProductNameMost() {
        return productNameMost;
    }

    public Integer getQuantityLeast() {
        return quantityLeast;
    }

}