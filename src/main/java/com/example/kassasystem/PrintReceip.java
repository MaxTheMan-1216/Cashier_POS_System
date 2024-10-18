package com.example.kassasystem;

import Server.Product;
import javafx.scene.control.TableView;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class PrintReceip {

    public void convertHtmlToJpg(String outputImagePath, TableView<Product> ProductTable) {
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
}
