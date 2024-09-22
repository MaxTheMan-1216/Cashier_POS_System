package Server;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ProductRequest{

    public static String productInfoBarcode(String barcode) throws IOException, InterruptedException {
        String url = "http://localhost:9003/rest/findByBarCode/" + barcode;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()  // HTTP GET request
                .build();

        HttpResponse<String> status = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println(status.body()); // for debuging

        return Convert(status.body());
    }


    public static String Convert(String string){

        String nameKey = "\"name\":\""; // Where to search for the value
        int nameStartIndex = string.indexOf(nameKey) + nameKey.length();
        int nameEndIndex = string.indexOf("\"", nameStartIndex);
        String nameValue = string.substring(nameStartIndex, nameEndIndex);

        String vatKey = "\"vat\":\"";// Where to search for the value
        int vatStartIndex = string.indexOf(vatKey) + vatKey.length(); // Finds the position of the desired value
        int vatEndIndex = string.indexOf("\"", vatStartIndex);
        String vatValue = string.substring(vatStartIndex, vatEndIndex); //Creates a new substring of the main string, wich is the value

        System.out.println("Name: " + nameValue);
        System.out.println("VAT: " + vatValue);
        return nameValue;
    }

}
