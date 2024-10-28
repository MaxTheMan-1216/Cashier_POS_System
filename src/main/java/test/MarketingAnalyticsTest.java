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
    void testGetPopularProducts_InvalidDateRange() {
        LocalDate startDate = LocalDate.of(2023, 1, 1);
        LocalDate endDate = LocalDate.of(2023, 12, 31);

        MarketingAnalytics.MarketingAnalyticsException exception = assertThrows(
                MarketingAnalytics.MarketingAnalyticsException.class,
                () -> analytics.getPopularProducts(startDate, endDate)
        );

        assertEquals("Error retrieving popular products", exception.getMessage());
    }

    @Test
    void testGetPopularProducts_NoSalesData() throws Exception {
        LocalDate startDate = LocalDate.of(1900, 1, 1);
        LocalDate endDate = LocalDate.of(1900, 12, 31);

        MarketingAnalytics.MarketingAnalyticsException exception = assertThrows(
                MarketingAnalytics.MarketingAnalyticsException.class,
                () -> analytics.getPopularProducts(startDate, endDate)
        );

        assertEquals("Error retrieving popular products", exception.getMessage());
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

        assertEquals("Customer ID cannot be empty", exception.getMessage());
    }

    @Test
    void testGetCustomerPurchaseHistory_NoDataFound() throws Exception {
        String customerId = "nonexistent-id";

        MarketingAnalytics.MarketingAnalyticsException exception = assertThrows(
                MarketingAnalytics.MarketingAnalyticsException.class,
                () -> analytics.getCustomerPurchaseHistory(customerId)
        );

        assertEquals("Error retrieving customer purchase history", exception.getMessage());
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

        assertEquals("Invalid sex value. Must be M, F, or O", exception.getMessage());
    }
}
