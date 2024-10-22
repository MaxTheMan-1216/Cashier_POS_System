package Marketing;

import Sale.SaleAnalytics;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import java.time.LocalDate;
import java.util.Map;

public class Analytics2 {

    private SaleAnalytics saleAnalytics; // Use SaleAnalytics for product sales data

    // Constructor
    public Analytics2(SaleAnalytics saleAnalytics) {
        this.saleAnalytics = saleAnalytics;
    }

    // Method to get the most popular product for a date range
    public String getMostPopularProduct(LocalDate startDate, LocalDate endDate) {
        return saleAnalytics.getMostSoldItem(startDate, endDate);
    }

    // Method to get the least popular product for a date range
    public String getLeastPopularProduct(LocalDate startDate, LocalDate endDate) {
        return saleAnalytics.getLeastSoldItem(startDate, endDate);
    }

    // Additional logic could be added to include buyer demographics (age, sex) if available.
}
