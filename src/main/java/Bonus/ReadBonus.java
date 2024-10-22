package Bonus;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ReadBonus {

    public String getBCustomerByNum(String num) throws IOException, InterruptedException {
        requestBonusInfo(num);


        return "";
    }

    public String requestBonusInfo(String number) throws IOException, InterruptedException {

        String url = "http://localhost:9004/rest/findByCustomerNo/"+number;
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()  // HTTP GET request
                .build();

        HttpResponse<String> status = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(status.body());
        return status.body();
    }



}
