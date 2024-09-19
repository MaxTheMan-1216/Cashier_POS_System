package Server;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static Server.request.httpGET;
import static Server.request.httpPOST;

public class input {

    public static void read() throws IOException, InterruptedException {
        String cashBoxOpen = "http://localhost:9001/cashbox/open"; // Opens the CashBox
        HttpResponse<String> post = httpPOST(cashBoxOpen);
        System.out.println(post);
        System.out.println(post.body());


        String cardReaderPostUrl = "http://localhost:9002/cardreader/waitForPayment";

        // Create the HttpClient
        HttpClient client = HttpClient.newHttpClient();

        // Prepare the POST request with form data
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(cardReaderPostUrl))
                .header("Content-Type", "application/x-www-form-urlencoded") // Specify form data
                .POST(HttpRequest.BodyPublishers.ofString("amount=42")) // The form data for POST
                .build();

        // Send the request and get the response
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // Print the response status code and body
        System.out.println("Status code: " + response.statusCode());
        System.out.println("Response body: " + response.body());


        String CardReaderStatus = "http://localhost:9002/cardreader/status"; // Reads the status of the payment
        HttpResponse<String> get2 = httpGET(CardReaderStatus);
        System.out.println(get2);
        System.out.println(get2.body());


    }
}
