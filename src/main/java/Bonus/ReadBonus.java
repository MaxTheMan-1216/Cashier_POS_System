package Bonus;

import java.io.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class ReadBonus {

    private static final String BONUS_FILE = "C:/Users/weste/project-pvp24-grupp__1-4/customer_bonus.txt"; // File to store bonus data

    // Method to request customer bonus info from the API
    public String requestBonusInfo(String number) throws IOException, InterruptedException {
        String url = "http://localhost:9004/rest/findByCustomerNo/" + number;
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());
        return response.body(); // For debugging, you might want to parse this further
    }

    // Method to store price with the customer's bonus card
    public void bonusPrice(String bonusCardNumber, double price) throws IOException {
        String record = bonusCardNumber + "," + price;
        Files.write(Paths.get(BONUS_FILE), (record + System.lineSeparator()).getBytes(), StandardOpenOption.APPEND, StandardOpenOption.CREATE);
        System.out.println("Stored price for bonus card: " + bonusCardNumber);
    }

    // Method to retrieve the bonus amount using the customer bonus number


    // Method to retrieve the bonus amount using the customer bonus number
    public Double getBonusAmount(String bonusCardNumber) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(BONUS_FILE));
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts[0].equals(bonusCardNumber)) {
                return Double.parseDouble(parts[1]);
            }
        }
        return null; // Bonus card number not found
    }

    // Method to update the stored sum with a new price
    public void updateBonusAmount(String bonusCardNumber, double newPrice) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(BONUS_FILE));
        List<String> updatedLines = new ArrayList<>();
        boolean found = false;

        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts[0].equals(bonusCardNumber)) {
                LocalDate currentDate = LocalDate.now(); // Update with the new date
                updatedLines.add(bonusCardNumber + "," + newPrice + "," + currentDate); // Store new price and current date
                found = true;
            } else {
                updatedLines.add(line);
            }
        }

        if (found) {
            Files.write(Paths.get(BONUS_FILE), updatedLines);
            System.out.println("Updated price for bonus card: " + bonusCardNumber);
        } else {
            System.out.println("Bonus card number not found.");
        }
    }

    // Method to return the date when the bonus was last updated
    public LocalDate getBonusUpdateDate(String bonusCardNumber) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(BONUS_FILE));
        for (String line : lines) {
            String[] parts = line.split(",");
            if (parts[0].equals(bonusCardNumber)) {
                return LocalDate.parse(parts[2]); // Return the date from the record
            }
        }
        return null; // Bonus card number not found or no date available
    }
}
