package com.example.kassasystem;

import Server.Product;
import javafx.scene.control.TableView;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

// Class responsible for generating a receipt image from a table of products
public class PrintReceip {

    /**
     * Converts the product data in a TableView to a JPG image.
     *
     * @param outputImagePath The file path where the generated image will be saved.
     * @param ProductTable    The TableView containing the product information to be rendered.
     */
    public void convertHtmlToJpg(String outputImagePath, TableView<Product> ProductTable) {
        int width = 800;  // Set desired width for the image
        int height = 600; // Set desired height for the image
        // Create a BufferedImage to draw on
        BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

        // Create a Graphics2D object to perform the drawing operations
        Graphics2D g2d = bufferedImage.createGraphics();

        // Fill the background with white color
        g2d.setColor(Color.WHITE);
        g2d.fillRect(0, 0, width, height);

        // Set the font for drawing text
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        g2d.setColor(Color.BLACK);

        // Define starting position for the table
        int x = 50; // X position for the table
        int y = 50; // Y position for the table
        int rowHeight = 30; // Height of each row in the table
        int columnWidth = 200; // Width of each column in the table

        // Draw the table header
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect(x, y, columnWidth * 3, rowHeight); // Header background

        g2d.setColor(Color.BLACK);
        g2d.drawRect(x, y, columnWidth * 3, rowHeight); // Header border

        // Draw header labels
        g2d.drawString("Product Name", x + 10, y + 20);
        g2d.drawString("Quantity", x + columnWidth + 10, y + 20);
        g2d.drawString("Price", x + columnWidth * 2 + 10, y + 20);

        // Move down to the next row for product entries
        y += rowHeight;

        // Draw the table rows for each product in the TableView
        g2d.setColor(Color.BLACK);
        for (Product product : ProductTable.getItems()) {
            // Draw each cell for the product information
            g2d.drawRect(x, y, columnWidth, rowHeight); // Product Name cell
            g2d.drawString(product.getProductName(), x + 10, y + 20); // Product Name

            g2d.drawRect(x + columnWidth, y, columnWidth, rowHeight); // Quantity cell
            g2d.drawString(String.valueOf(product.getQuantity()), x + columnWidth + 10, y + 20); // Quantity

            g2d.drawRect(x + columnWidth * 2, y, columnWidth, rowHeight); // Price cell
            g2d.drawString(product.getPrice(), x + columnWidth * 2 + 10, y + 20); // Price

            // Move down for the next row
            y += rowHeight;
        }

        // Dispose of the graphics context to release resources
        g2d.dispose();

        // Save the BufferedImage as a JPG file
        try {
            ImageIO.write(bufferedImage, "jpg", new File(outputImagePath));
            System.out.println("Image saved successfully: " + outputImagePath);
        } catch (IOException e) {
            // Print stack trace if an error occurs during image saving
            e.printStackTrace();
        }
    }
}