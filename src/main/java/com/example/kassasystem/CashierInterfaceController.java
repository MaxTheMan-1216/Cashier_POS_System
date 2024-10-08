package com.example.kassasystem;

import Server.Product;
import Server.SearchByKeyWord;
import Server.input;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class CashierInterfaceController {

    private SearchByKeyWord search = new SearchByKeyWord();
    private input in = new input();
    private List<TotalSumObserver> observers = new ArrayList<>();
    private Double totalsum = 0.0;
    private TotalSumSubject totalSumSubject;


    @FXML private Button openCashRegisterButton;
    @FXML private Button addItemButton;
    @FXML private Button addSelectedItemButton;
    @FXML private Button removeItemButton;
    @FXML private Button applyDiscountButton;
    @FXML private Button SerachButton;
    @FXML private Button shelfButton;
    @FXML private Button ReShelfButton;
    @FXML private Label totalBill;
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

    // Initializes the controller class
    @FXML
    public void initialize() throws IOException, InterruptedException {
        TotalSumObserver observer = new TotalSumObserver() {
            @Override
            public void updateTotalSum(double totalSum) {
                // Observer's reaction to total sum updates
                System.out.println("Total sum updated to: " + totalSum);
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
        }
    }

    public void setSubject(TotalSumSubject totalSumSubject) {
        this.totalSumSubject = totalSumSubject;
        // Optionally, add this controller as an observer of the total sum if needed
        totalSumSubject.addObserver(new TotalSumObserver() {
            @Override
            public void updateTotalSum(double totalSum) {
                // Handle updates from TotalSumSubject here, if needed
            }
        });
    }

    public void updateTotal(double total) {
        this.totalsum = total;
        totalBill.setText(String.format("$%.2f", total));
        totalSumSubject.setTotalSum(total);
        notifyObservers();  // Notify observers about the updated total
    }


    private void setupPaymentMenu() {
        paymentMenuButton.getItems().clear();
        MenuItem cashMenuItem = new MenuItem("Cash Payment");
        MenuItem creditCardMenuItem = new MenuItem("Credit Card Payment");
        MenuItem bonusCardMenuItem = new MenuItem("Apply Bonus Card");
        MenuItem PartialPaymentMenuItem = new MenuItem("Partial Payment");


        cashMenuItem.setOnAction(event -> handleCashPayment());
        creditCardMenuItem.setOnAction(event -> handleCreditCardPayment());
        bonusCardMenuItem.setOnAction(event -> handleApplyBonusCard());
        PartialPaymentMenuItem.setOnAction(event -> openPartialPaymentWindow());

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

    public void PrintSelected() {
        StringBuilder htmlContent = new StringBuilder();
        htmlContent.append("<html><head><title>Receipt</title></head><body>");
        htmlContent.append("<h1>Receipt</h1>");
        htmlContent.append("<table border='1'>");
        htmlContent.append("<tr><th>Product Name</th><th>Quantity</th><th>Price</th></tr>");

        for (Product product : ProductTable.getItems()) {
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
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(
                Paths.get(directory + fileName).toAbsolutePath().toString()))) {
            writer.write(content);
        } catch (IOException e) {
            e.printStackTrace();
        }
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
                ProductTable.refresh();
                updateTotal(totalsum);
            }
        });
    }

    public void handleCashPayment() {
        // Implement cash payment logic here
    }

    public void handleCreditCardPayment() {
        // Implement credit card payment logic here
    }

    public void handleApplyBonusCard() {
        // Implement bonus card logic here
    }

}