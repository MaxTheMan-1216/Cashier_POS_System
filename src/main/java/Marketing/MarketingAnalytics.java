package Marketing;


import Sale.SaleAnalytics;
import Server.Product;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class MarketingAnalytics {
    private SaleAnalytics saleAnalytics;

    public MarketingAnalytics() {
        this.saleAnalytics = new SaleAnalytics();
    }

    // Method to get popular products for a specific time period
    public Map<String, Integer> getPopularProducts(LocalDate startDate, LocalDate endDate) {
        Map<String, Integer> productSales = new HashMap<>();

        // Loop through each date in the range
        for (LocalDate date = startDate; !date.isAfter(endDate); date = date.plusDays(1)) {
            Map<String, Integer> dailySales = saleAnalytics.getSoldItemsByDate(date);
            for (Map.Entry<String, Integer> entry : dailySales.entrySet()) {
                productSales.put(entry.getKey(), productSales.getOrDefault(entry.getKey(), 0) + entry.getValue());
            }
        }

        return productSales;
    }

    // Method to get the most popular product
    public Map<String, Integer> getMostPopularProduct(LocalDate startDate, LocalDate endDate) {
        Map<String, Integer> MostpopularProducts = getPopularProducts(startDate, endDate);
        return MostpopularProducts;

    }

    // Method to get the least popular product
    public Map<String, Integer> getLeastPopularProduct(LocalDate startDate, LocalDate endDate) {
        Map<String, Integer> LeastpopularProducts = getPopularProducts(startDate, endDate);
        return LeastpopularProducts;

    }
}
