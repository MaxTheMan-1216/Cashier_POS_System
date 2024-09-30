package com.example.kassasystem;

import Server.Product;
import Server.SearchByKeyWord;
import Server.input;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;

public class CashierInterfaceController {
    SearchByKeyWord search = new SearchByKeyWord();
    input in = new input();

    Double totalsum = 0.0;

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
    @FXML private ListView<Product> itemListView;  // Use itemListView here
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
        ProductTextField.setCellValueFactory(new PropertyValueFactory<>("productName"));
        ProductPrice.setCellValueFactory(new PropertyValueFactory<>("price"));
        ProductQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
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

    public void updateTotal(double total) {
        totalBill.setText(String.format("$%.2f", total));
    }

    private void setupPaymentMenu() {
        paymentMenuButton.getItems().clear();
        MenuItem splitPayment = new MenuItem("Split");
        MenuItem cashMenuItem = new MenuItem("Cash Payment");
        MenuItem creditCardMenuItem = new MenuItem("Credit Card Payment");
        MenuItem bonusCardMenuItem = new MenuItem("Apply Bonus Card");

        cashMenuItem.setOnAction(event -> handleCashPayment());
        creditCardMenuItem.setOnAction(event -> handleCreditCardPayment());
        bonusCardMenuItem.setOnAction(event -> handleApplyBonusCard());

        paymentMenuButton.getItems().addAll(cashMenuItem, creditCardMenuItem, bonusCardMenuItem, splitPayment);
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
                AddItems(itemListView.getSelectionModel().getSelectedItem().getBarcode());
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
            }
        });
    }

    private void SearchItem() {
        try {
            String text = SearchByK.getText();
            if (!text.isEmpty()) {
                itemListView.getItems().add(search.findProductByKeyWord(text));
            } else {
                System.out.println("No keyword found");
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
            itemListView.getItems().clear(); // Clear the item list view after reshelving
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
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(Paths.get(directory + fileName).toAbsolutePath().toString()))) {
            writer.write(content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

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
        Product newProduct = new Product(barcode);

        boolean productExists = false;

        for (Product product : ProductTable.getItems()) {
            if (product.getBarcode().equals(newProduct.getBarcode())) {
                product.incrementQuantity();
                productExists = true;
                totalsum += Double.parseDouble(newProduct.getPrice());
            }
        }

        if (!productExists) {
            newProduct.setQuantity(1);
            ProductTable.getItems().add(newProduct);
            totalsum += Double.parseDouble(newProduct.getPrice());
        }

        ProductTable.refresh();
        updateTotal(totalsum);
        System.out.println("Sum total: " + totalsum);
    }

    public void AddBack(Product p) {
        boolean productExists = false;

        for (Product product : ProductTable.getItems()) {
            if (product.getBarcode().equals(p.getBarcode())) {
                product.incrementQuantity();
                productExists = true;
                totalsum += Double.parseDouble(p.getPrice());
            }
        }

        if (!productExists) {
            p.setQuantity(1);
            ProductTable.getItems().add(p);
            totalsum += Double.parseDouble(p.getPrice());
        }

        ProductTable.refresh();
        updateTotal(totalsum);
        System.out.println("Sum total: " + totalsum);
    }

    private void handleRemoveItem() {
        removeItemButton.setOnAction(event -> {
            Product selectedProduct = ProductTable.getSelectionModel().getSelectedItem();
            if (selectedProduct != null) {
                if (selectedProduct.getQuantity() > 1) {
                    selectedProduct.decrementQuantity();
                    totalsum -= Double.parseDouble(selectedProduct.getPrice());
                } else {
                    totalsum -= Double.parseDouble(selectedProduct.getPrice()) * selectedProduct.getQuantity();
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

    public void handleSplit(ActionEvent actionEvent) {

    }
}