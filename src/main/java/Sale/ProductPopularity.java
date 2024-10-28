package Sale;

/**
 * Represents a product's popularity for displaying in a table, including quantity sold, and information on
 * most and least popularity
 */
public class ProductPopularity {
    private final int quantitySold;
    private final String popularityMost;
    private final String popularityLeast;

    public ProductPopularity(int quantitySold, String popularityMost, String popularityLeast) {
        this.quantitySold = quantitySold;
        this.popularityMost = popularityMost;
        this.popularityLeast = popularityLeast;
    }

    public int getQuantitySold() {
        return quantitySold;
    }

    public String getPopularityMost() {
        return popularityMost;
    }

    public String getPopularityLeast() {
        return popularityLeast;
    }
}