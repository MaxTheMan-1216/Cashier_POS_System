package Sale;

import Sale.priceoffer;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    private String filePath;
    private List<priceoffer> specialOffers;

    public ProductManager(String filePath) {
        this.filePath = filePath;
        this.specialOffers = new ArrayList<>();
    }

    // Method to read the price of a product based on its barcode
    public double getPriceByBarcode(String barcode) {
        double price = -1; // Default value if barcode is not found

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2 && parts[0].trim().equals(barcode)) {
                    price = Double.parseDouble(parts[1].trim()); // Parse the price as double
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return price; // Return the price or -1 if not found
    }

    // Method to update the price of a product based on its barcode
    public boolean updatePriceByBarcode(String barcode, double newPrice) {
        boolean updated = false;
        StringBuilder fileContent = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2 && parts[0].trim().equals(barcode)) {
                    fileContent.append(barcode).append(", ").append(newPrice).append("\n");
                    updated = true; // Set updated to true if barcode is found
                } else {
                    fileContent.append(line).append("\n"); // Retain existing line
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // If updated, write the new content back to the file
        if (updated) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
                bw.write(fileContent.toString());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return updated; // Return true if the price was updated, otherwise false
    }

    // Method to add a special offer
    public void addSpecialOffer(String productName, double discountPercentage, LocalDate startDate, LocalDate endDate, boolean isForBonusCustomers) {
        priceoffer offer = new priceoffer(productName, discountPercentage, startDate, endDate, isForBonusCustomers);
        specialOffers.add(offer);
    }

    // Method to display all special offers
    public void displaySpecialOffers() {
        if (specialOffers.isEmpty()) {
            System.out.println("No special offers available.");
            return;
        }

        System.out.println("Special Offers:");
        for (priceoffer offer : specialOffers) {
            System.out.println(offer.displayOffer());
        }
    }

    public static void main(String[] args) {
        ProductManager pm = new ProductManager("products.txt");

        // Add a special offer
        pm.addSpecialOffer("Laptop", 15.0, LocalDate.now(), LocalDate.now().plusDays(30), false);
        pm.addSpecialOffer("Phone", 10.0, LocalDate.now(), LocalDate.now().plusDays(15), true);

        // Display special offers
        pm.displaySpecialOffers();

        // Example usage of price methods
        String barcodeToRead = "123456789"; // Sample barcode
        double price = pm.getPriceByBarcode(barcodeToRead);
        System.out.println("Price for barcode " + barcodeToRead + ": " + price);

        String barcodeToUpdate = "123456789"; // Sample barcode to update
        double newPrice = 29.99; // New price to set
        boolean isUpdated = pm.updatePriceByBarcode(barcodeToUpdate, newPrice);
        if (isUpdated) {
            System.out.println("Price updated for barcode " + barcodeToUpdate);
        } else {
            System.out.println("Barcode " + barcodeToUpdate + " not found.");
        }
    }
}
