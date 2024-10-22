package Server;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;

import Sale.ProductManager;

public class Product {
    private String productName;
    private String keyWord;
    private String price = "0";
    private Double vatPro;
    private String barCode;
    private int quantity;
    private LocalDate date;

    private ProductManager manage = new ProductManager("C:/Users/weste/project-pvp24-grupp__1-4/Produktpriser.txt");

    // Constructor
    public Product(String barcode) throws IOException, InterruptedException {
        LocalDate currentDate = LocalDate.now();
        this.barCode = barcode;
        this.productName = productInfoBarcode(barcode);
        this.keyWord = productInfoBarcode(barcode);
        this.price = String.valueOf(manage.getPriceByBarcode(barcode) * (1 + vatPro / 100));
        this.quantity = 1;  // Initial quantity set to 1
        this.date = currentDate;
    }

    // Fetch product info using barcode
    public String productInfoBarcode(String barcode) throws IOException, InterruptedException {
        String url = "http://localhost:9003/rest/findByBarCode/" + barcode;
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Accept", "application/json")
                .GET()  // HTTP GET request
                .build();

        HttpResponse<String> status = client.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(status.body()); // For debugging

        return Convert(status.body());
    }

    // Extract product name and VAT from API response
    public String Convert(String string) {
        String nameKey = "\"name\":\"";
        int nameStartIndex = string.indexOf(nameKey) + nameKey.length();
        int nameEndIndex = string.indexOf("\"", nameStartIndex);
        String nameValue = string.substring(nameStartIndex, nameEndIndex);

        String vatKey = "\"vat\":\"";
        int vatStartIndex = string.indexOf(vatKey) + vatKey.length();
        int vatEndIndex = string.indexOf("\"", vatStartIndex);
        String vatValue = string.substring(vatStartIndex, vatEndIndex);
        vatPro = Double.parseDouble(vatValue);

        System.out.println("Name: " + nameValue);
        System.out.println("VAT: " + vatValue);

        return nameValue;
    }

    // Getter methods
    public String getProductName() {
        return productName;
    }

    public String getKeyWord() {
        return keyWord;
    }

    public String getPrice() {
        return price;
    }


    public String getBarcode() {
        return barCode;
    }
    public void setPrice(String price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void incrementQuantity() {
        this.quantity++;
    }

    public LocalDate getDate(){
        return date;
    }

    public void decrementQuantity() {
        if (this.quantity > 0) {
            this.quantity--;
        }
    }
}
