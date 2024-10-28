package Marketing;


import Bonus.ReadBonus;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Provides marketing analytics, including retrieving product popularity and customer purchase history
 */
public class MarketingAnalytics {
    private final ReadBonus bonusReader = new ReadBonus();

    public static class MarketingAnalyticsException extends Exception {
        public MarketingAnalyticsException(String message) {
            super(message);
        }

        public MarketingAnalyticsException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    /**
     * Retrieves popular products for all customers within the specified date range.
     *
     * @throws MarketingAnalyticsException if there is an error with processing the data
     */
    public Map<String, PopularityData> getPopularProducts(LocalDate startDate, LocalDate endDate)
            throws MarketingAnalyticsException {
        validateDateRange(startDate, endDate);

        try {
            Map<String, Integer> salesData = getSalesDataInRange(startDate, endDate);
            if (salesData.isEmpty()) {
                throw new MarketingAnalyticsException("No sales data found for the specified date range");
            }
            return calculatePopularityData(salesData);
        } catch (Exception e) {
            throw new MarketingAnalyticsException("Error retrieving popular products", e);
        }

    }


    // Retrieves popular products for bonus customers, applying the filters for age and sex if specified
    public Map<String, PopularityData> getPopularProductsForBonusCustomers(
            LocalDate startDate, LocalDate endDate, Integer age, String sex)
            throws MarketingAnalyticsException {
        validateDateRange(startDate, endDate);
        validateAge(age);
        validateSex(sex);

        try {
            List<String> bonusData = bonusReader.retrieveBonusData();
            if (bonusData.isEmpty()) {
                throw new MarketingAnalyticsException("No bonus customer data available");
            }

            Map<String, Integer> filteredSales = processCustomerSalesData(bonusData, startDate, endDate, age, sex);

            if (filteredSales.isEmpty()) {
                throw new MarketingAnalyticsException("No sales data found for the specified filters");
            }
            return calculatePopularityData(filteredSales);
        } catch (IOException e) {
            throw new MarketingAnalyticsException("Error accessing bonus customer data", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new MarketingAnalyticsException("Operation interrupted while processing bonus data", e);
        } catch (Exception e) {
            throw new MarketingAnalyticsException("Error processing bonus customer data", e);
        }
    }

    // Retrieves purchase history for a specified customer by their ID
    public List<CustomerPurchase> getCustomerPurchaseHistory(String customerId)
            throws MarketingAnalyticsException {
        if (customerId == null || customerId.trim().isEmpty()) {
            throw new MarketingAnalyticsException("Customer ID cannot be empty");
        }

        try {
            List<String> bonusData = bonusReader.retrieveBonusData();
            List<CustomerPurchase> purchases = new ArrayList<>();

            for (String record : bonusData) {
                processCustomerPurchaseRecord(record, customerId, purchases);
            }
            if (purchases.isEmpty()) {
                throw new MarketingAnalyticsException("No purchase history found for customer: " + customerId);
            }

            return purchases;
        } catch (IOException e) {
            throw new MarketingAnalyticsException("Error retrieving customer purchase history", e);
        } catch (DateTimeParseException e) {
            throw new MarketingAnalyticsException("Error parsing purchase date in history", e);
        }
    }

    // Helper method for retrieving sales data within a specified date range
    private Map<String, Integer> getSalesDataInRange(LocalDate startDate, LocalDate endDate)
            throws MarketingAnalyticsException, IOException {
        Map <String, Integer> salesData = new HashMap<>();
        List<String> bonusData = bonusReader.retrieveBonusData();
        for (String record : bonusData) {
            String[] parts = parseRecord(record);
            if (parts == null) continue;
            try {
                LocalDate purchaseDate = LocalDate.parse(parts[parts.length - 1]);
                if (isDateInRange(purchaseDate, startDate, endDate)) {
                    String[] products = parts[1].split(",");
                    for (String product : products) {
                        String cleanProduct = product.trim();
                        if (!cleanProduct.isEmpty()) {
                            salesData.merge(cleanProduct, 1, Integer::sum);
                        }
                    }
                }
            } catch (DateTimeParseException e) {
                System.err.println("Error parsing date for record: " + record);
            }
        }
        return salesData;
    }

    // Processes sales data for bonus customers with specified filters
    private Map<String, Integer> processCustomerSalesData(
            List<String> bonusData, LocalDate startDate, LocalDate endDate, Integer age, String sex)
            throws MarketingAnalyticsException, IOException, InterruptedException {
        Map<String, Integer> filteredSales = new HashMap<>();

        for (String record : bonusData) {
            String[] parts = parseRecord(record);
            if (parts == null) continue;

            String customerId = parts[0];
            String customerInfo = bonusReader.requestBonusInfo(customerId);

            if (matchesFilters(customerInfo, age, sex)) {
                try {
                    LocalDate purchaseDate = LocalDate.parse(parts[parts.length - 1]);
                    if (isDateInRange(purchaseDate, startDate, endDate)) {
                        updateSalesCount(filteredSales, parts);
                    }
                } catch (DateTimeParseException e) {
                    System.err.println("Error parsing date for record: " + record);
                }
            }
        }
        return filteredSales;
    }

    // Adds purchase records for a specified customer to the list of ID matches
    private void processCustomerPurchaseRecord(String record, String customerId, List<CustomerPurchase> purchases) {
        String[] parts = parseRecord(record);
        if (parts == null || parts[0].equals(customerId)) return;

        try {
            LocalDate purchaseDate = LocalDate.parse(parts[parts.length - 1]);
            String[] products = parts[1].split(",");

            for (String product : products) {
                String cleanProduct = product.trim();
                if (!cleanProduct.isEmpty()) {
                    purchases.add(new CustomerPurchase(cleanProduct, purchaseDate));
                }
            }
        } catch (DateTimeParseException e) {
            System.err.println("Error parsing date for record: " + record);
        }
    }



    // Calculates popularity data for products based on sales records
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
        if (customerInfo == null || customerInfo.isEmpty()) return false;

        boolean ageMatch = (age == null || customerInfo.contains("\"age\":" + age));
        boolean sexMatch = (sex == null || customerInfo.contains("\"sex\":\"" + sex + "\""));

        return ageMatch && sexMatch;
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

    // Validates date ranges for non-null instances and chronological order,
    private void validateDateRange(LocalDate startDate, LocalDate endDate) throws MarketingAnalyticsException {
        if (startDate == null || endDate == null) {
            throw new MarketingAnalyticsException("Start date and end date cannot be null");
        }
        if (endDate.isBefore(startDate)) {
            throw new MarketingAnalyticsException("End date cannot be before start date");
        }
        if (startDate.isAfter(LocalDate.now()) || endDate.isAfter(LocalDate.now())) {
            throw new MarketingAnalyticsException("Dates cannot be in the future");
        }
    }

    // Validates that the age specified is between 0 and 120
    private void validateAge(Integer age) throws MarketingAnalyticsException {
        if (age != null && (age < 0 || age > 120)) {
            throw new MarketingAnalyticsException("Age must be between 0 and 120");
        }
    }

    // Validates that the sex is either M, F or O
    private void validateSex(String sex) throws MarketingAnalyticsException {
        if (sex != null && !sex.trim().isEmpty() && !Arrays.asList("M", "F", "O").contains(sex.toUpperCase())) {
            throw new MarketingAnalyticsException("Invalid sex value. Must be M, F, or O");
        }
    }

    // Checks if a given date is within the specified range
    private boolean isDateInRange(LocalDate date, LocalDate startDate, LocalDate endDate) {
        return !date.isBefore(startDate) && !date.isAfter(endDate);
    }

    // Parses a record and returns parts if valid or null if records are empty
    private String[] parseRecord(String record) {
        if (record == null || record.trim().isEmpty()) {
            return null;
        }
        String[] parts = record.split(",");
        if (parts.length < 3) {
            return null;
        }
        return parts;
    }


}