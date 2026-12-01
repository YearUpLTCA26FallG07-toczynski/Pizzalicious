
package com.pluralsight.models;

import com.pluralsight.interfaces.MenuItem;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {

    public void saveReceipt(Order order) throws IOException {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        String fileName =
                LocalDateTime.now().format(formatter) + ".txt";

        Path folder = Path.of("receipts");

        Files.createDirectories(folder);

        Path file = folder.resolve(fileName);

        StringBuilder receipt = new StringBuilder();

        receipt.append("===== PIZZA-LICIOUS RECEIPT =====\n\n");

        for (MenuItem item : order.getItems()) {

            receipt.append(item.getDescription()).append("\n");

            receipt.append("Price: $")
                    .append(item.getPrice())
                    .append("\n\n");
        }

        receipt.append("-------------------------------\n");
        receipt.append("TOTAL: $").append(order.getTotalPrice());
        receipt.append("\n===============================\n");

        Files.writeString(file, receipt.toString());

        System.out.println("Receipt saved: " + file);
    }
}
