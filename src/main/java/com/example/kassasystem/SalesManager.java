package com.example.kassasystem;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.time.LocalDate;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SalesManager {
    private static final String url= "http://localhost:9004/rest/";
    private static final Logger LOGGER = Logger.getLogger(SalesManager.class.getName());

    // Defines the price of a given product
    public String defineProductPrice(String productId, double price) throws IOException, InterruptedException {
        String url= "http://localhost:9004/rest/" + "defineProductPrice/" + productId + "/" + price;
        String requestBody = String.format("{\"productId\": \"%s\", \"price\": %f}", productId, price);

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .POST(BodyPublishers.ofString(requestBody))
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                return response.body();
            } else {
                LOGGER.log(Level.SEVERE, "Failed to define product price: " + response.statusCode() + " " + response.body());
                return "Failed to define product price: " + response.statusCode() + " " + response.body();
            }
        }catch (IOException | InterruptedException e) {
            LOGGER.log(Level.SEVERE, "Error defining product price: " + e.getMessage());
            return "Error defining product price: " + e.getMessage();

        }
    }

    // Defines a special offer for a given product
    public String defineSpecialOffer(String productId, double discount, LocalDate startDate, LocalDate endDate, boolean forBonusCustomers) throws IOException, InterruptedException {
        String url = "http://localhost:9004/rest/" + "defineSpecialOffer";
        String requestBody = String.format("{\"productId\": \"%s\", \"discount\": %f, \"startDate\": \"%s\", \"endDate\": \"%s\", \"forBonusCustomers\": %b}", productId, discount, startDate, endDate, forBonusCustomers);

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .POST(BodyPublishers.ofString(requestBody))
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                return response.body();
            } else {
                LOGGER.log(Level.SEVERE, "Failed to define special offer: " + response.statusCode() + " " + response.body());
                return "Failed to define special offer: " + response.statusCode() + " " + response.body();
            }
        } catch (IOException | InterruptedException e) {
            LOGGER.log(Level.SEVERE, "Error defining special offer: " + e.getMessage());
            return "Error defining special offer: " + e.getMessage();
        }
    }

    // Retrieves sold items information for a specific product on a given date
    public String getSoldItemsInfo(String productId, LocalDate date, String customerNumber) throws IOException, InterruptedException {
        String url = "http://localhost:9004/rest/" +"getSoldItemsInfo";
        String requestBody = String.format("{\"productId\": \"%s\", \"date\": \"%s\", \"customerNumber\": \"%s\"}", productId, date, customerNumber);

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .POST(BodyPublishers.ofString(requestBody))
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                return response.body();
            }else {
                LOGGER.log(Level.SEVERE, "Failed to get sold items info: " + response.statusCode() + " " + response.body());
                return "Failed to get sold items info: " + response.statusCode() + " " + response.body();
            }
        }
        catch (IOException | InterruptedException e) {
            LOGGER.log(Level.SEVERE, "Error getting sold items info: " + e.getMessage());
            return "Error getting sold items info: " + e.getMessage();
        }
    }
}