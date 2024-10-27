package Marketing;

/**
 * Represents data related to the popularity of the product, including quantity sold, popularity rank,
 * and total number of products
 */
public class PopularityData {
    private int quantitySold;
    private int popularityRank;
    private int totalProducts;

    public PopularityData(int quantitySold, int popularityRank, int totalProducts) {
        this.quantitySold = quantitySold;
        this.popularityRank = popularityRank;
        this.totalProducts = totalProducts;
    }
    public int getQuantitySold() {
        return quantitySold;
    }
    public int getPopularityRank() {
        return popularityRank;
    }
    public int getTotalProducts() {
        return totalProducts;
    }
}
