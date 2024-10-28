package Marketing;


import Bonus.ReadBonus;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Provides marketing analytics, including retrieving product popularity and customer purchase history
 */
public class MarketingAnalytics {
    private final ReadBonus bonusReader = new ReadBonus();

    // Retrieves popular products for all customers within the specified date range
    public Map<String, PopularityData> getPopularProducts(LocalDate startDate, LocalDate endDate) {
        Map<String, Integer> salesData = getSalesDataInRange(startDate, endDate);
        return calculatePopularityData(salesData);
    }

    // Mock method to retrieve sales data for a given data range
    private Map<String, Integer> getSalesDataInRange(LocalDate startDate, LocalDate endDate) {
        return new HashMap<>();
    }

    // Retrieves popular products for bonus customers, applying the filters for age and sex if specified
    public Map<String, PopularityData> getPopularProductsForBonusCustomers(
            LocalDate startDate, LocalDate endDate, Integer age, String sex) {
        try {
            List<String> bonusData = bonusReader.retrieveBonusData();
            Map<String, Integer> filteredSales = new HashMap<>();

            for (String record : bonusData) {
                String[] parts = record.split(",");
                if (parts.length < 2) continue;

                String customerId = parts[0];
                String customerInfo = bonusReader.requestBonusInfo(customerId);

                if (matchesFilters(customerInfo, age, sex)) {
                    LocalDate purchaseDate = LocalDate.parse(parts[parts.length - 1]);
                    if (!purchaseDate.isBefore(startDate) && !purchaseDate.isAfter(endDate)) {
                        updateSalesCount(filteredSales, parts);
                    }
                }
            }

            return calculatePopularityData(filteredSales);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return new HashMap<>();
        }
    }

    // Retrieves purchase history for a specified customer by their ID
    public List<CustomerPurchase> getCustomerPurchaseHistory(String customerId) throws IOException {
        List<String> bonusData = bonusReader.retrieveBonusData();
        List<CustomerPurchase> purchases = new ArrayList<>();

        for (String record : bonusData) {
            String[] parts = record.split(",");
            if (parts.length < 3) continue;

            if (parts[0].equals(customerId)) {
                LocalDate purchaseDate = LocalDate.parse(parts[parts.length - 1]);
                String[] products = parts[1].split(",");
                for (String product : products) {
                    if (!product.trim().isEmpty()) {
                        purchases.add(new CustomerPurchase(product.trim(), purchaseDate));
                    }
                }
            }
        }
        return purchases;
    }

    // Calculates popularity data from sales records, sorting them by popularity
    private Map<String, PopularityData> calculatePopularityData(Map<String, Integer> salesData) {
        List<Map.Entry<String, Integer>> sortedEntries = salesData.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .collect(Collectors.toList());
        Map<String, PopularityData> popularityData = new HashMap<>();
        int totalProducts = sortedEntries.size();

        for (int i = 0; i < totalProducts; i++) {
            Map.Entry<String, Integer> entry = sortedEntries.get(i);
            popularityData.put(entry.getKey(), new PopularityData(
                    entry.getValue(),
                    i + 1,
                    totalProducts
            ));
        }

        return popularityData;
    }

    // Checks the customer's information for matches specified by the filters for age and sex
    private boolean matchesFilters(String customerInfo, Integer age, String sex) {
        return (age == null || customerInfo.contains("\"age\":" + age)) &&
                (sex == null || customerInfo.contains("\"sex\":\"" + sex + "\""));
    }

    // Updates the sales count for products in a filtered sales map.
    private void updateSalesCount(Map<String, Integer> filteredSales, String[] parts) {
        if (parts.length < 2) return;
        String[] products = parts[1].split(",");
        for (String product : products) {
            String cleanProduct = product.trim();
            if (!cleanProduct.isEmpty()) {
                filteredSales.merge(cleanProduct, 1, Integer::sum);
            }
        }
    }

}