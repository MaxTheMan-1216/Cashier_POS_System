package Server;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Product{
    String productName;
    String keyWord;
    String price = "0";
    Double vatPro;
    String barCode;
    String barcode;
    int quantity = 0;
    pricLista priceList = new pricLista();

    public Product(String string) throws IOException, InterruptedException {
        //double priceInt = priceList.priceForProuct(string)*(1+vatPro/100);
        this.barCode = string;
        this.productName = productInfoBarcode(string);
        this.keyWord = productInfoBarcode(string);
        this.price = String.valueOf(priceList.priceForProuct(string)*(1+vatPro/100));
        this.barcode = barcode;
        this.quantity = 1;

    }

    public String productInfoBarcode(String barcode) throws IOException, InterruptedException {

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


    public String Convert(String string){

        String nameKey = "\"name\":\""; // Where to search for the value
        int nameStartIndex = string.indexOf(nameKey) + nameKey.length();
        int nameEndIndex = string.indexOf("\"", nameStartIndex);
        String nameValue = string.substring(nameStartIndex, nameEndIndex);

        String vatKey = "\"vat\":\"";// Where to search for the value
        int vatStartIndex = string.indexOf(vatKey) + vatKey.length(); // Finds the position of the desired value
        int vatEndIndex = string.indexOf("\"", vatStartIndex);
        String vatValue = string.substring(vatStartIndex, vatEndIndex); //Creates a new substring of the main string, wich is the value
        vatPro = Double.parseDouble(vatValue);
        System.out.println("Name: " + nameValue);
        System.out.println("VAT: " + vatValue);

        return nameValue;
    }

    public String getProductName(){
        return productName;
    }
    public String getkeyWord(){
        return keyWord;
    }
    public String getPrice(){
        return price;
    }
    public String getBarcode(){
        return barCode;
    }
    public int getQuantity(){
        return quantity;
    }
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
}
