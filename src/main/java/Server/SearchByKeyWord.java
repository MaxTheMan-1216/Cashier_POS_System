package Server;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class SearchByKeyWord {

    public String Value(String keyword) throws IOException, InterruptedException {
        String url = "http://localhost:9003/rest/findByKeyword/"+keyword;
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()  // HTTP GET request
                .build();

        HttpResponse<String> status = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println(status.body());
        return status.body();
    }
    public Product findProductByKeyWord(String input) throws IOException, InterruptedException {
        String string = Value(input);
        String nameKey = "\"barCode\":\""; // Where to search for the value
        int nameStartIndex = string.indexOf(nameKey) + nameKey.length();
        int nameEndIndex = string.indexOf("\"", nameStartIndex);
        String nameValue = string.substring(nameStartIndex, nameEndIndex);
        Product product = new Product(nameValue);
        return product;
    }
}
