package Marketing;

import Bonus.ReadBonus;
import Sale.SaleAnalytics;
import Server.Product;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class CustomerPurchaseHistory {

    private ReadBonus readBonus; // Use ReadBonus to get customer data
    private SaleAnalytics saleAnalytics; // Use SaleAnalytics to get sales data

    // Constructor
    public CustomerPurchaseHistory(ReadBonus readBonus, SaleAnalytics saleAnalytics) {
        this.readBonus = readBonus;
        this.saleAnalytics = saleAnalytics;
    }

    // Method to get the products a bonus customer has bought
    /*public Map<LocalDate, Integer> getProductsBoughtByCustomer(String bonusCardNumber) throws IOException, InterruptedException {
        // Fetch customer details using bonus card number
        String customerData = readBonus.requestBonusByCard(bonusCardNumber, "2024", "12");  // Example request
        String customerNo = extractCustomerNumber(customerData);

        // Assuming you have a way to link customerNo with purchases in SaleAnalytics
        Product product = getProductByCustomer(customerNo); // Define how you get the product by customer
        return saleAnalytics.getSoldDataByProduct(product);
    }
*/
    // Helper method to extract customer number from the XML response
    private String extractCustomerNumber(String customerData) {
        String startTag = "<customerNo>";
        String endTag = "</customerNo>";
        int startIndex = customerData.indexOf(startTag) + startTag.length();
        int endIndex = customerData.indexOf(endTag);
        return customerData.substring(startIndex, endIndex);
    }

    // Placeholder for getting product by customer
    /*private Product getProductByCustomer(String customerNo) throws IOException, InterruptedException {
        // Implement a method to fetch product(s) based on the customer number
        return new Product();  // Replace with actual logic
    }*/
}
