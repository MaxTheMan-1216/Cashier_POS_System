package com.example.kassasystem;

import Server.Product;
import Server.SearchByKeyWord;
import Server.ShoppingCart;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;

import Server.input;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;


// Controller class for the Cashier Interface, Handles user interactions and business logic for the cashier system.
public class CashierInterfaceController {
    input in = new input();
    SearchByKeyWord search = new SearchByKeyWord();
    ListView<Product> listView = new ListView();

    // FXML annotated fields - these will be injected by the FXMLLoader
    Double totalsum = 0.0;
    @FXML private Button openCashRegisterButton;
    @FXML private Button addItemButton;
    @FXML private Button addSelectedItemButton;
    @FXML private Button removeItemButton;
    @FXML private Button applyDiscountButton;
    @FXML private Button SerachButton;
    @FXML private Button shelfButton;
    @FXML private Button ReShelfButton;
    @FXML private String total;
    @FXML private Label totalBill;
    @FXML private TextField itemInputField;
    @FXML private MenuButton paymentMenuButton;
    @FXML private ListView<Product> itemListView;
    @FXML private TextField BarcodeTextField;
    @FXML private TableView<Product> Product;
    @FXML private TableColumn ProductTextField;
    @FXML private TableColumn ProductQuantity;
    @FXML private TableColumn ProductPrice;
    @FXML private TableColumn ProductVat;
    @FXML private CheckBox print;
    @FXML private TextField SearchByK;


    // Initializes the controller class
    @FXML
    public void initialize() throws IOException, InterruptedException {
        ProductTextField.setCellValueFactory(new PropertyValueFactory<>("productName"));
        ProductPrice.setCellValueFactory(new PropertyValueFactory<>("Price"));
        ProductQuantity.setCellValueFactory(new PropertyValueFactory<>("Quantity"));
        setupOpenCashRegisterButton();
        setupPaymentMenu();
        handleAddItem();
        handleRemoveItem();
        setupAddItemButton();
        handleAddSelectedItem();
        ShelfCart();
        ReShelfCart();
        print.setOnAction(event -> PrintSelected());
    }

    // Opens a new window for the partial payment process
    @FXML
    private void openPartialPaymentWindow() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("PartialPayment.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Partial Payment");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Updates the total bill label with the latest total amount
    public void updateTotal(double total) {
        totalBill.setText(String.format("$%.2f", total));  // Update the total label with formatted total
    }

    // Sets up the payment menu with different payment options
    private void setupPaymentMenu() {

        paymentMenuButton.getItems().clear();
        MenuItem PartialPayment = new MenuItem("PartialPayment");
        MenuItem cashMenuItem = new MenuItem("Cash Payment");
        MenuItem creditCardMenuItem = new MenuItem("Credit Card Payment");
        MenuItem bonusCardMenuItem = new MenuItem("Apply Bonus Card");

        cashMenuItem.setOnAction(event -> handleCashPayment());
        creditCardMenuItem.setOnAction(event -> handleCreditCardPayment());
        bonusCardMenuItem.setOnAction(event -> handleApplyBonusCard());
        PartialPayment.setOnAction(event -> openPartialPaymentWindow());

        paymentMenuButton.getItems().addAll(cashMenuItem, creditCardMenuItem, bonusCardMenuItem, PartialPayment);
    }

    // Sets up the open cash register button
    private void setupOpenCashRegisterButton() {
        openCashRegisterButton.setOnAction(event -> {
            try {

                in.OpenCashBox();
                print.setSelected(false);
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        });
    }

    private void setupAddItemButton() {
        SerachButton.setOnAction(event -> {
            System.out.println("Search");
            SearchItem();
        });
    }

    private void handleAddSelectedItem() throws IOException, InterruptedException {
        addSelectedItemButton.setOnAction(event ->{
            try {
                AddItems(itemListView.getSelectionModel().getSelectedItem().getBarcode());
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            // Implementation needed
        });
    }

    private void SearchItem(){
        try {
            String text = SearchByK.getText();
            if(!text.isEmpty()){
                itemListView.getItems().add(search.findProductByKeyWord(text));
            }
            else{
                System.out.println("No keyword found");
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    public void ShelfCart(){
        shelfButton.setOnAction(event ->{

            for (Product p : Product.getItems()) {
                //Product.getItems().
                listView.getItems().add(p);
            }
            for (Product p : listView.getItems()) {
                System.out.println(p.getProductName());
            }
        });
    }



    public void ReShelfCart(){
        ReShelfButton.setOnAction(event ->{
            for (Product p : listView.getItems()) {
                AddBack(p);
                System.out.println(p.getProductName());
            }

        });
    }



    public void PrintSelected() {
        StringBuilder htmlContent = new StringBuilder();
        htmlContent.append("<html><head><title>Receipt</title></head><body>");
        htmlContent.append("<h1>Receipt</h1>");
        htmlContent.append("<table border='1'>");
        htmlContent.append("<tr><th>Product Name</th><th>Quantity</th><th>Price</th></tr>");

        for (Product product : Product.getItems()) {
            htmlContent.append("<tr>")
                    .append("<td>").append(product.getProductName()).append("</td>")
                    .append("<td>").append(product.getQuantity()).append("</td>")
                    .append("<td>").append(product.getPrice()).append("</td>")
                    .append("</tr>");
        }

        htmlContent.append("</table></body></html>");

        saveHtmlFile("ProductList.html", htmlContent.toString());
    }
    private void saveHtmlFile(String fileName, String content) {
        String directory = "C:/Users/Ebbe Westerberg/project-pvp24-grupp__1-4/PVP_Project_1/";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(Paths.get(directory + fileName).toAbsolutePath().toString()))) {
            writer.write(content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

   /*
     try {
        ShoppingCart cart = new ShoppingCart("Pillu");
    } catch (IOException e) {
        throw new RuntimeException(e);
    } catch (InterruptedException e) {
        throw new RuntimeException(e);
    }
*/

    private void handleAddItem() {
        addItemButton.setOnAction(event -> {
            try {
                String barcode = BarcodeTextField.getText();
                AddItems(barcode);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public void AddItems(String barcode) throws IOException, InterruptedException {
        Product newProduct = new Product(barcode); // Fetches product info based on the barcode

        boolean productExists = false;

        for (Product product : Product.getItems()) {
            if (product.getBarcode().equals(newProduct.getBarcode())) {
                product.setQuantity(product.getQuantity() + 1);
                productExists = true;
                totalsum += newProduct.getQuantity()*Double.parseDouble(newProduct.getPrice());
            }
        }

        if (!productExists) {
            newProduct.setQuantity(1); // Set initial quantity to 1
            Product.getItems().add(newProduct);

            totalsum += newProduct.getQuantity()*Double.parseDouble(newProduct.getPrice());
        }

        Product.refresh();
        updateTotal(totalsum);
        System.out.println("Sum total: "+totalsum);
    }

    public void AddBack(Product p){
        boolean productExists = false;
        for (Product product : Product.getItems()) {
            if (product.getBarcode().equals(p.getBarcode())) {
                product.setQuantity(product.getQuantity() + 1);
                productExists = true;
                totalsum += p.getQuantity()*Double.parseDouble(p.getPrice());
            }
        }

        if (!productExists) {
            p.setQuantity(1); // Set initial quantity to 1
            Product.getItems().add(p);

            totalsum += p.getQuantity()*Double.parseDouble(p.getPrice());
        }

        Product.refresh();
        updateTotal(totalsum);
        System.out.println("Sum total: "+totalsum);
    }




    private void handleRemoveItem() {
        // Implementation needed
        removeItemButton.setOnAction(event -> {
            if(Product.getSelectionModel().getSelectedItem() != null) {
                if (Product.getSelectionModel().getSelectedItem().getQuantity() > 1) {
                    Product.getSelectionModel().getSelectedItem().setQuantity(Product.getSelectionModel().getSelectedItem().getQuantity() - 1);
                } else {
                    Product.getItems().remove(Product.getSelectionModel().getSelectedItem());
                }
                Product.refresh();
                totalsum = totalsum- Double.parseDouble(Product.getSelectionModel().getSelectedItem().getPrice());
                updateTotal(totalsum);
                System.out.println("Sum total: "+totalsum);
            }
            else{
                System.out.println("Product not selected");
            }
        });
    }

    private void handleApplyDiscount() {
        // Implementation needed
    }

    // Handles the cash payment process
    public void handleCashPayment() {
        System.out.println("Processing cash payment...");

    }

    // Handles the credit card payment process
    public void handleCreditCardPayment() {
        System.out.println("Processing credit card payment...");
        print.setSelected(false);
        try {
            if(totalsum>0) {
                if(in.PutPrice(String.valueOf(totalsum)).equals("ACCEPTED")){
                    System.out.println("Payment Completed");
                    //TableView.getItems().clear();

                }
            }
            else{
                System.out.println("0 dollars");
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Handles bonus cards
    public void handleApplyBonusCard() {
        System.out.println("Applying bonus card...");
    }

}