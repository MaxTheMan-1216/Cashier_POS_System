package Server;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import static Server.request.httpGET;
import static Server.request.httpPOST;


public class input {

    public void OpenCashBox() throws IOException, InterruptedException {
        String cashBoxOpen = "http://localhost:9001/cashbox/open"; // Opens the CashBox
        HttpResponse<String> post = httpPOST(cashBoxOpen);
        System.out.println(post);
        System.out.println(post.body());
    }


    public String PutPrice(String summa) throws IOException, InterruptedException {
        String cardReaderPostUrl = "http://localhost:9002/cardreader/waitForPayment";
        // Create the HttpClient
        HttpClient client = HttpClient.newHttpClient();

        // Prepare the POST request with form data
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(cardReaderPostUrl))
                .header("Content-Type", "application/x-www-form-urlencoded") // Specify form data
                .POST(HttpRequest.BodyPublishers.ofString("amount="+summa)) // The form data for POST
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString()); // Send the request and get the response
        Process pro = new Process();
        input in = new input();


        return pro.Read(in.ReturnStatusCard());
    }

    public String status(){ // Gets the CardReader status
        String cardReaderStatus = "http://localhost:9002/cardreader/status";
        HttpResponse<String> status = httpGET(cardReaderStatus);
        return status.body();
    }




    public String ReturnStatusCard() throws IOException, InterruptedException {
        HttpResponse<String> Result = null;
        String statusResponse;

        while (true) {
            statusResponse = status();

            if (statusResponse.contains("DONE")) {
                String cardReaderResult = "http://localhost:9002/cardreader/result";
                Result = httpGET(cardReaderResult);
                break;
            }

            Thread.sleep(2000); // 2-second delay so that the programs don't crash
        }
        if(Result==null){
            String cardReaderResetUrl = "http://localhost:9002/cardreader/reset";
            httpPOST(cardReaderResetUrl);
            return "Nothing found";
        }
        else {
            String cardReaderResetUrl = "http://localhost:9002/cardreader/reset";
            httpPOST(cardReaderResetUrl);
            return ( Result.body());

        }
    }

}
