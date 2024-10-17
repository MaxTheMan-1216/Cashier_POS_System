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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class CashierInterfaceController {


    private SearchByKeyWord search = new SearchByKeyWord();
    input in = new input();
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

    @FXML
    public void initialize() throws IOException, InterruptedException {
        TotalSumObserver observer = new TotalSumObserver() {
            @Override
            public void updateTotalSum(double totalSum) {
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
    public void openPartialPaymentWindow() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("PartialPayment.fxml"));
        Parent root = loader.load();
        PartialPaymentController controller = loader.getController();
        controller.setTotalsum(getTotalsum());

        Stage stage = new Stage();
        stage.setTitle("Partial Payment");
        stage.setScene(new Scene(root));
        stage.show();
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
        totalSumSubject.addObserver(new TotalSumObserver() {
            @Override
            public void updateTotalSum(double totalSum) {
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
        bonusCardMenuItem.setOnAction(event -> handleApplyBonusCard());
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
        String directory = "C:/Users/weste/project-pvp24-grupp__1-4";
        File directoryFile = new File(directory);
        if (!directoryFile.exists()) {
            directoryFile.mkdirs(); // Create directory if it does not exist
        }

        convertHtmlToJpg(directory + "/ProductList.jpg"); // Full output path


    }

    /*private void saveHtmlFile(String fileName, String content) {
        String directory = "C:/Users/weste/project-pvp24-grupp__1-4";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(
                Paths.get(directory + fileName).toAbsolutePath().toString()))) {
            writer.write(content);

            convertHtmlToJpg(directory + fileName, directory + "ProductList.jpg");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
*/
    private void convertHtmlToJpg( String outputImagePath) {
        int width = 800;  // Set desired width
        int height = 600; // Set desired height
        BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        Graphics2D g2d = bufferedImage.createGraphics();

        // Fill background
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height);

        // Set font
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        g2d.setColor(Color.BLACK);

        // Draw the table
        int x = 50; // X position for the table
        int y = 50; // Y position for the table
        int rowHeight = 30; // Height of each row
        int columnWidth = 200; // Width of each column

        // Draw table header
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect(x, y, columnWidth * 3, rowHeight); // Header background

        g2d.setColor(Color.BLACK);
        g2d.drawRect(x, y, columnWidth * 3, rowHeight); // Header border

        g2d.drawString("Product Name", x + 10, y + 20);
        g2d.drawString("Quantity", x + columnWidth + 10, y + 20);
        g2d.drawString("Price", x + columnWidth * 2 + 10, y + 20);

        y += rowHeight; // Move down to the next row

        // Draw the table rows
        g2d.setColor(Color.BLACK);
        for (Product product : ProductTable.getItems()) {
            // Draw each cell for the product information
            g2d.drawRect(x, y, columnWidth, rowHeight); // Product Name cell
            g2d.drawString(product.getProductName(), x + 10, y + 20); // Product Name

            g2d.drawRect(x + columnWidth, y, columnWidth, rowHeight); // Quantity cell
            g2d.drawString(String.valueOf(product.getQuantity()), x + columnWidth + 10, y + 20); // Quantity

            g2d.drawRect(x + columnWidth * 2, y, columnWidth, rowHeight); // Price cell
            g2d.drawString(product.getPrice(), x + columnWidth * 2 + 10, y + 20); // Price

            y += rowHeight; // Move down for the next row
        }

        g2d.dispose();

        try {
            ImageIO.write(bufferedImage, "jpg", new File(outputImagePath));
            System.out.println("Image saved successfully: " + outputImagePath);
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
        ProductTable.getItems().clear();
        itemListView.getItems().clear();
        statusCheck("Payment accepted");
        updateTotal(0.0);
    }


    public void handleCreditCardPayment(double sum) throws IOException, InterruptedException {

        String readStatus = in.PutPrice(String.valueOf(sum));

        if(readStatus.equals("ACCEPTED")){
            System.out.println("payment accepted");
            ProductTable.getItems().clear();
            itemListView.getItems().clear();
            updateTotal(0.0);
            statusCheck("Payment accepted");
        }
        else{
            System.out.println("shit");

            statusCheck("Payment failed: " +readStatus);

        }

        // Implement credit card payment logic here
    }

    public void handleApplyBonusCard() {
        // Implement bonus card logic here
    }

    public void handleSplit() {
        // Handle splitting the payment
    }

    public void handlePartialPayment() {
        // Handle partial payment

    }

    public void statusCheck(String st) {
        status.setText(st);
    }
    public double getTotalsum(){
        return totalsum;
    }


    public void handleCreditPayment(ActionEvent actionEvent) {
    }
}
