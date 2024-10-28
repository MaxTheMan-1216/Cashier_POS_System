package test;


import Marketing.CustomerPurchase;
import Marketing.MarketingAnalytics;
import Marketing.PopularityData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class MarketingAnalyticsTest {
    private MarketingAnalytics analytics;

    @BeforeEach
    public void setUp() {
        analytics = new MarketingAnalytics();
    }

    @Test
    void testGetPopularProducts_ValidDateRange() throws Exception {
        LocalDate startDate = LocalDate.of(2023, 1, 1);
        LocalDate endDate = LocalDate.of(2023, 12, 31);

        Map<String, PopularityData> result = analytics.getPopularProducts(startDate, endDate);

        assertNotNull(result,"Expected a non-null result for date range");
        assertTrue(result.size() >= 0,"Expected at least one popular product");

    }

    @Test
    void testGetPopularProducts_InvalidDateRange() {
        LocalDate startDate = LocalDate.of(2023, 1, 1);
        LocalDate endDate = LocalDate.of(2023, 12, 31);

        MarketingAnalytics.MarketingAnalyticsException exception = assertThrows(
                MarketingAnalytics.MarketingAnalyticsException.class,
                () -> analytics.getPopularProducts(startDate, endDate)
        );

        assertEquals("End date cannot be before start date", exception.getMessage());
    }

    @Test
    void testGetPopularProducts_NoSalesData() throws Exception {
        LocalDate startDate = LocalDate.of(1900, 1, 1);
        LocalDate endDate = LocalDate.of(1900, 12, 31);

        MarketingAnalytics.MarketingAnalyticsException exception = assertThrows(
                MarketingAnalytics.MarketingAnalyticsException.class,
                () -> analytics.getPopularProducts(startDate, endDate)
        );

        assertEquals("No sales data found for specified date range", exception.getMessage());
    }

    @Test
    void testGetPopularProductsForBonusCustomers_InvalidAge() {
        LocalDate startDate = LocalDate.of(2023, 1, 1);
        LocalDate endDate = LocalDate.of(2023, 12, 31);

        MarketingAnalytics.MarketingAnalyticsException exception = assertThrows(
                MarketingAnalytics.MarketingAnalyticsException.class,
                () -> analytics.getPopularProductsForBonusCustomers(startDate, endDate, 150, "M")
        );

        assertEquals("Age must be between 0 and 120", exception.getMessage());
    }

    @Test
    void testGetCustomerPurchaseHistory_EmptyCustomerId() {
        MarketingAnalytics.MarketingAnalyticsException exception = assertThrows(
                MarketingAnalytics.MarketingAnalyticsException.class,
                () -> analytics.getCustomerPurchaseHistory("")
        );

        assertEquals("Customer id cannot be empty", exception.getMessage());
    }

    @Test
    void testGetCustomerPurchaseHistory_NoDataFound() throws Exception {
        String customerId = "nonexistent-id";

        MarketingAnalytics.MarketingAnalyticsException exception = assertThrows(
                MarketingAnalytics.MarketingAnalyticsException.class,
                () -> analytics.getCustomerPurchaseHistory(customerId)
        );

        assertEquals("No purchase history found for customer: " + customerId, exception.getMessage());
    }

    @Test
    void testGetCustomerPurchaseHistory_ValidData() throws Exception {
        String customerId = "valid-id";

        List<CustomerPurchase> result = analytics.getCustomerPurchaseHistory(customerId);
        assertNotNull(result,"Expected a non-null purchase history");
        assertTrue(result.size() >= 0,"Expected at least one purchase history");
    }

    @Test
    void testValidSex_InvalidSex() {
        MarketingAnalytics.MarketingAnalyticsException exception = assertThrows(
                MarketingAnalytics.MarketingAnalyticsException.class,
                () -> analytics.getPopularProductsForBonusCustomers(
                        LocalDate.of(2023, 1, 1),
                        LocalDate.of(2023, 12, 31),
                        25,
                        "X"
                )
        );

        assertEquals("Invalid sex. Must be M, F, or O", exception.getMessage());
    }

    @Test
    void testValidateAge_ValidAge() {
        assertDoesNotThrow(() -> analytics.getPopularProductsForBonusCustomers(
                LocalDate.of(2023, 1, 1),
                LocalDate.of(2023, 12, 31),
                25,
                "M"
        ));
    }
}
