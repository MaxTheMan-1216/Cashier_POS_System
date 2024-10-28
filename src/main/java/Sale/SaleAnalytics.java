package Sale;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;
import Server.Product;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class SaleAnalytics {

    private final String salesDataFile = "C:/Users/weste/project-pvp24-grupp__1-4/sales_data.txt";

    // Method to store sold items in a text file
    public void storeSoldItems(TableView<Product> productTable, LocalDate date) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(salesDataFile, true))) {
            ObservableList<Product> products = productTable.getItems();
            for (Product product : products) {
                // Assuming Product has a method getSoldQuantity() to get the quantity sold
                int quantitySold = product.getQuantity(); // Replace with the actual method to get sold quantity
                if (quantitySold > 0) {
                    writer.write(product.getProductName() + "," + quantitySold + "," + date.toString());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Method to read the text file and return sold items for a given date
    public Map<String, Integer> getSoldItemsByDate(LocalDate date) {
        Map<String, Integer> soldItems = new HashMap<>();
        String line;

        try (BufferedReader reader = new BufferedReader(new FileReader(salesDataFile))) {
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String productName = parts[0];
                int quantity = Integer.parseInt(parts[1]);
                LocalDate soldDate = LocalDate.parse(parts[2]);

                if (soldDate.equals(date)) {
                    soldItems.put(productName, soldItems.getOrDefault(productName, 0) + quantity);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return soldItems;
    }

    // Method to return dates and amounts sold for a specific product
    public Map<LocalDate, Integer> getSoldDataByProduct(Product product) {
        Map<LocalDate, Integer> salesData = new HashMap<>();
        String line;

        try (BufferedReader reader = new BufferedReader(new FileReader(salesDataFile))) {
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String productName = parts[0];
                int quantity = Integer.parseInt(parts[1]);
                LocalDate soldDate = LocalDate.parse(parts[2]);

                if (productName.equals(product.getProductName())) {
                    salesData.put(soldDate, salesData.getOrDefault(soldDate, 0) + quantity);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return salesData;
    }

    // Method to get the most sold item in a specified date range
    public String getMostSoldItem(LocalDate startDate, LocalDate endDate) {
        Map<String, Integer> soldItems = getSoldItemsInRange(startDate, endDate);
        return soldItems.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No sales data available");
    }

    // Method to get the least sold item in a specified date range
    public String getLeastSoldItem(LocalDate startDate, LocalDate endDate) {
        Map<String, Integer> soldItems = getSoldItemsInRange(startDate, endDate);
        return soldItems.entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No sales data available");
    }

    // Retrieves a map of sold items within a specified date range
    public Map<String, Integer> getSoldItemsInRange(LocalDate startDate, LocalDate endDate) {
        Map<String, Integer> soldItems = new HashMap<>();
        String line;

        try (BufferedReader reader = new BufferedReader(new FileReader(salesDataFile))) {
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                String productName = parts[0];
                int quantity = Integer.parseInt(parts[1]);
                LocalDate soldDate = LocalDate.parse(parts[2]);

                if (!soldDate.isBefore(startDate) && !soldDate.isAfter(endDate)) {
                    soldItems.put(productName, soldItems.getOrDefault(productName, 0) + quantity);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return soldItems;
    }

}

