package com.example.kassasystem;

import Bonus.ReadBonus;
import Sale.SaleAnalytics;
import Server.Product;
import Server.SearchByKeyWord;
import Server.input;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.util.Callback;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.stage.Modality;



public class CashierInterfaceController {
    private Stage primaryStage;

    private SaleAnalytics analytics = new SaleAnalytics();
    private SearchByKeyWord search = new SearchByKeyWord();
    ReadBonus bonus = new ReadBonus();
    private double discountProcent = 0.1;
    PrintReceip re = new PrintReceip();
    input in = new input();
    private List<TotalSumObserver> observers = new ArrayList<>();
    private Double totalsum = 0.0;
    private TotalSumSubject totalSumSubject;
    String directory = "C:/Users/Ebbe Westerberg/project-pvp24-grupp__1-4/PVP_Project_1";


    @FXML private Button openCashRegisterButton;
    @FXML private Button addItemButton;
    @FXML private Button addSelectedItemButton;
    @FXML private Button removeItemButton;
    @FXML private Button applyDiscountButton;
    @FXML private Button SerachButton;
    @FXML private Button shelfButton;
    @FXML private Button ReShelfButton;
    @FXML private Label totalBill;
    @FXML public TextArea status;
    @FXML private TextField itemInputField;
    @FXML private MenuButton paymentMenuButton;
    @FXML private MenuButton managementMenuButton;
    @FXML private ListView<Product> itemListView;
    @FXML private TextField BarcodeTextField;
    @FXML private TableView<Product> ProductTable;
    @FXML private TableColumn<Product, String> ProductTextField;
    @FXML private TableColumn<Product, Integer> ProductQuantity;
    @FXML private TableColumn<Product, String> ProductPrice;
    @FXML private CheckBox print;
    @FXML private TextField SearchByK;
    private Map<Product, Integer> productQuantityMap = new HashMap<>();


    @FXML
    public void initialize() throws IOException, InterruptedException {
        TotalSumObserver observer = new TotalSumObserver() {
            @Override
            public void updateTotalSum(double totalSum) {
                System.out.println("Total sum updated to: " + totalSum);
            }

            @Override
            public void updateProductList(TableView<Product> talbe) {

            }

            @Override
            public void updateTextField(String text) {

            }


        };
        addObserver(observer);
        ProductTextField.setCellValueFactory(new PropertyValueFactory<>("productName"));
        ProductPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        ProductQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        setupOpenCashRegisterButton();
        setupPaymentMenu();
        setupManagementMenu();
        setupAddItemButton();
        handleAddItem();
        handleRemoveItem();
        handleAddSelectedItem();
        handleApplyDiscount();
        ShelfCart();
        ReShelfCart();
        print.setOnAction(event -> re.convertHtmlToJpg(directory + "/ProductList.jpg",ProductTable)); // Full output path);
    }

    public void setPrimaryStage(Stage stage) {
        this.primaryStage = stage;
    }

    // Opens a new window for the partial payment process
    @FXML
    public void openPartialPaymentWindow() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("PartialPayment.fxml"));
        Parent root = loader.load();
        PartialPaymentController controller = loader.getController();
        controller.setTotalsum(getTotalsum());
        controller.setCashierInterface(this);
        Stage stage = new Stage();
        stage.setTitle("Partial Payment");
        stage.setScene(new Scene(root));
        stage.show();
    }

    private void launchMakePaymentUI() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("MakePayment.fxml"));
        Parent root = loader.load();

        // Get the controller instance from the FXMLLoader
        MakePaymentController paymentController = loader.getController();

        // Set the CashierInterfaceController as the controller reference
        paymentController.setController(this); // Ensure this references the correct instance

        Stage paymentStage = new Stage();
        paymentStage.setTitle("Make Payment");
        paymentStage.setScene(new Scene(root));

        // Set the stage to be modal (optional, to block interaction with the main window)
        paymentStage.initOwner(primaryStage);
        paymentStage.initModality(Modality.WINDOW_MODAL); // Makes the payment window modal

        paymentStage.showAndWait(); // Wait for the payment window to close
    }


    @FXML
    private void openSalesManagementWindow() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("SalesManagement.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Sales Management");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void openMarketingAnalysisWindow() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("MarketingAnalysis.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Marketing Analysis");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void addObserver(TotalSumObserver observer) {
        observers.add(observer);
        System.out.println("observer: " + observer);
    }

    public void removeObserver(TotalSumObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (TotalSumObserver observer : observers) {
            System.out.println("notifyed: "+ observer.toString());
            observer.updateTotalSum(totalsum);
            observer.updateProductList(ProductTable);
            observer.updateTextField(status.getText());
        }
    }

    public void setSubject(TotalSumSubject totalSumSubject) {
        this.totalSumSubject = totalSumSubject;
        totalSumSubject.addObserver(new TotalSumObserver() {
            @Override
            public void updateTotalSum(double totalSum) {
            }

            @Override
            public void updateProductList(TableView<Product> talbe) {

            }

            @Override
            public void updateTextField(String text) {

            }


        });
    }

    public void updateTotal(double total) {
        this.totalsum = total;
        totalBill.setText(String.format("$%.2f", total));
        totalSumSubject.setTotalSum(total);
        notifyObservers();
    }


    private void setupPaymentMenu() {
        paymentMenuButton.getItems().clear();
        MenuItem cashMenuItem = new MenuItem("Cash Payment");
        MenuItem creditCardMenuItem = new MenuItem("Credit Card Payment");
        MenuItem bonusCardMenuItem = new MenuItem("Apply Bonus Card");
        MenuItem PartialPaymentMenuItem = new MenuItem("Partial Payment");


        cashMenuItem.setOnAction(event -> handleCashPayment());
        creditCardMenuItem.setOnAction(event -> {
            try {
                handleCreditCardPayment(totalsum);
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        bonusCardMenuItem.setOnAction(event -> {
            try {
                handleApplyBonusCard();
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        PartialPaymentMenuItem.setOnAction(event -> {
            try {
                openPartialPaymentWindow();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        paymentMenuButton.getItems().addAll(cashMenuItem, creditCardMenuItem, bonusCardMenuItem, PartialPaymentMenuItem);
    }

    private void setupManagementMenu() {
        managementMenuButton.getItems().clear();
        MenuItem  managementMenuItem= new MenuItem("Sales Management");
        MenuItem  marketingAnalysisMenuItem = new MenuItem("Marketing Analysis");

        managementMenuItem.setOnAction(event -> openSalesManagementWindow());
        marketingAnalysisMenuItem.setOnAction(event -> openMarketingAnalysisWindow());

        managementMenuButton.getItems().addAll(managementMenuItem, marketingAnalysisMenuItem);
    }

    private void setupOpenCashRegisterButton() {
        openCashRegisterButton.setOnAction(event -> {
            try {
                in.OpenCashBox();
                print.setSelected(false);
                updateTotal(0.0);
                System.out.println("payment accepted");
                ProductTable.getItems().clear();
                itemListView.getItems().clear();
                statusCheck("Payment accepted");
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

    private void handleAddSelectedItem() {
        addSelectedItemButton.setOnAction(event -> {
            try {
                Product selectedItem = itemListView.getSelectionModel().getSelectedItem();
                if (selectedItem != null) {
                    AddItems(selectedItem.getBarcode());
                }
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        });
    }

    private void SearchItem() {
        try {
            String text = SearchByK.getText();
            if (!text.isEmpty()) {
                Product foundProduct = search.findProductByKeyWord(text);
                if (foundProduct != null) {
                    itemListView.getItems().add(foundProduct);
                } else {
                    System.out.println("Product not found");
                }
            } else {
                System.out.println("No keyword entered");
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
/*
    public void ShelfCart() {
        shelfButton.setOnAction(event -> {
            for (Product p : ProductTable.getItems()) {
                if (p.getQuantity() > 0) {
                    itemListView.getItems().add(p);
                    System.out.println("Shelving: " + p.getProductName() + ", Quantity: " + p.getQuantity());
                }
            }
        });
    }

    public void ReShelfCart() {
        ReShelfButton.setOnAction(event -> {
            for (Product p : itemListView.getItems()) {
                AddBack(p);
                System.out.println("Reshelved: " + p.getProductName() + ", Quantity: " + p.getQuantity());
            }
            itemListView.getItems().clear();
        });
    }
*/

    public void ShelfCart() {
        shelfButton.setOnAction(event -> {
            for (Product p : ProductTable.getItems()) {
                if (p.getQuantity() > 0) {
                    itemListView.getItems().add(p);
                    // Store the original product quantity safely
                    productQuantityMap.put(p, p.getQuantity());
                    System.out.println("Shelving: " + p.getProductName() + ", Quantity: " + p.getQuantity());
                }
            }
        });
    }

    public void ReShelfCart() {
        ReShelfButton.setOnAction(event -> {
            for (Product p : itemListView.getItems()) {
                // Retrieve the original quantity from the map
                int originalQuantity = productQuantityMap.getOrDefault(p, 0);
                p.setQuantity(originalQuantity);
                AddBack(p); // This method adds the product back with the correct quantity
                System.out.println("Reshelved: " + p.getProductName() + ", Quantity: " + p.getQuantity());
            }
            itemListView.getItems().clear();
            productQuantityMap.clear(); // Clear the map after reshelving
        });
    }



    private void handleAddItem() {
        addItemButton.setOnAction(event -> {
            try {
                String barcode = BarcodeTextField.getText();

                if (!barcode.isEmpty()) {
                    AddItems(barcode);
                } else {
                    System.out.println("No barcode entered");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public void AddItems(String barcode) throws IOException, InterruptedException {
        Product newProduct = new Product(barcode);
        boolean productExists = false;

        for (Product product : ProductTable.getItems()) {
            if (product.getBarcode().equals(newProduct.getBarcode())) {
                product.incrementQuantity();
                productExists = true;
                totalsum += Double.parseDouble(newProduct.getPrice());
                break;
            }
        }

        if (!productExists) {
            newProduct.setQuantity(1);
            ProductTable.getItems().add(newProduct);
            totalsum += Double.parseDouble(newProduct.getPrice());
        }
        UpdateTableView(ProductTable);
        notifyObservers();
        ProductTable.refresh();
        updateTotal(totalsum);
    }

    public void AddBack(Product p) {
        boolean productExists = false;

        for (Product product : ProductTable.getItems()) {
            if (product.getBarcode().equals(p.getBarcode())) {
                product.incrementQuantity();
                productExists = true;
                totalsum += Double.parseDouble(p.getPrice());
                break;
            }
        }

        if (!productExists) {
            p.setQuantity(1);
            ProductTable.getItems().add(p);
            totalsum += Double.parseDouble(p.getPrice());
        }

        ProductTable.refresh();
        updateTotal(totalsum);
    }

    private void handleRemoveItem() {
        removeItemButton.setOnAction(event -> {
            Product selectedProduct = ProductTable.getSelectionModel().getSelectedItem();
            if (selectedProduct != null) {
                if (selectedProduct.getQuantity() > 1) {
                    selectedProduct.decrementQuantity();
                    totalsum -= Double.parseDouble(selectedProduct.getPrice());
                } else {
                    totalsum -= Double.parseDouble(selectedProduct.getPrice());
                    ProductTable.getItems().remove(selectedProduct);
                }

                UpdateTableView(ProductTable);
                ProductTable.refresh();
                updateTotal(totalsum);
                notifyObservers();
            }
        });
    }
/*
    public void handleCashPayment() {
        // Launch the Make Payment UI and wait until it's closed

        // This code will now run only after the payment window is closed
        LocalDate currentDate = LocalDate.now();
        analytics.storeSoldItems(ProductTable, currentDate);
        ProductTable.getItems().clear();
        itemListView.getItems().clear();
        statusCheck("Payment accepted");
        updateTotal(0.0);
    }
*/
public void handleCashPayment() {
    try {
        // Launch the Make Payment UI and wait until it's closed
        launchMakePaymentUI();

        // This code will now run only after the payment window is closed
        LocalDate currentDate = LocalDate.now();
        analytics.storeSoldItems(ProductTable, currentDate);
        ProductTable.getItems().clear();
        itemListView.getItems().clear();
        statusCheck("Payment accepted");
        updateTotal(0.0);
    } catch (Exception e) {
        // Handle any exceptions that may occur when launching the payment UI
        e.printStackTrace();
        statusCheck("An error occurred while processing the payment.");
    }
}


    public void handleCreditCardPayment(double sum) throws IOException, InterruptedException {

        String readStatus = in.PutPrice(String.valueOf(sum));

        if(readStatus.equals("ACCEPTED")){
            System.out.println("payment accepted");
            clearStuf();
            statusCheck("Payment accepted");
        }
        else{
            System.out.println("shit");

            statusCheck("Payment failed: "+readStatus);

        }

        // Implement credit card payment logic here
    }
    public void clearStuf(){
        LocalDate currentDate = LocalDate.now();
        analytics.storeSoldItems(ProductTable,currentDate);
        ProductTable.getItems().clear();
        itemListView.getItems().clear();
        updateTotal(0.0);
    }

    public void handleApplyBonusCard() throws IOException, InterruptedException {

        LocalDate currentDate = LocalDate.now();
        //bonus.storeBonusData("1",ProductTable,currentDate);
        bonus.bonusPrice("1",totalsum);
        //bonus.requestBonusInfo("1");
        // Implement bonus card logic here
    }


    public void statusCheck(String st) {
        totalSumSubject.updateTextFieldStatus(st);
        status.setText(st);
    }
    public double getTotalsum(){
        return totalsum;
    }

    public void UpdateTableView(TableView<Product> table){
        totalSumSubject.updateTable(table);
    }

    public void handleApplyDiscount() {
        applyDiscountButton.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("DiscountManagement.fxml"));
                Parent root = loader.load();
                DiscountController discountController = loader.getController(); // Get the controller
                Stage discountStage = new Stage();
                discountStage.setTitle("Discount Management");
                discountStage.setScene(new Scene(root));
                discountStage.show();

                discountStage.setOnHidden(windowEvent -> {
                    double discountProcent = discountController.getDiscount(); // Fetch the discount value
                    Product product = ProductTable.getSelectionModel().getSelectedItem();

                    if (product != null) {
                        double sum = Double.parseDouble(product.getPrice());
                        double newSum = sum * (1 - discountProcent/100); // Apply the discount
                        product.setPrice(String.valueOf(newSum));
                        recalculateTotalSum();
                        updateTotal(totalsum);
                        ProductTable.refresh();
                    } else {
                        System.out.println("No product selected for discount.");
                    }
                });
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }


    public void recalculateTotalSum() { // Fritt fram o flytta på de här
        totalsum = (double) 0;
        for (Product product : ProductTable.getItems()) {
            totalsum += Double.parseDouble(product.getPrice()) * product.getQuantity();
        }
    }

    public void handleCreditPayment(ActionEvent actionEvent) {
    }

}