package com.example.etl;

import com.example.utilities.DatabaseUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductETL {

    public static void main(String[] args) throws Exception {

        int loaded = 0;
        int rejected = 0;

        List<String> rejectedRows = new ArrayList<>();
        rejectedRows.add("ProductID,ProductName,Price,Stock,Reason");

        DatabaseUtils.createProductsTable();

        String sql = "INSERT INTO products "
                + "(product_id, product_name, price, stock) "
                + "VALUES (?, ?, ?, ?)";

        try (FileInputStream fis = new FileInputStream("ProductData.xlsx");
             Workbook workbook = WorkbookFactory.create(fis);
             Connection connection = DatabaseUtils.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            Sheet sheet = workbook.getSheetAt(0);
            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);
                if (row == null) continue;

                String id = formatter.formatCellValue(row.getCell(0)).trim();
                String name = formatter.formatCellValue(row.getCell(1)).trim();
                String price = formatter.formatCellValue(row.getCell(2)).trim();
                String stock = formatter.formatCellValue(row.getCell(3)).trim();

                if (id.isEmpty() && name.isEmpty()
                        && price.isEmpty() && stock.isEmpty()) {
                    continue;
                }

                String reason = "";

                try {
                    int productId = Integer.parseInt(id);
                    BigDecimal productPrice = new BigDecimal(price);
                    int productStock = Integer.parseInt(stock);

                    name = name.trim();

                    if (productId <= 0) {
                        reason = "Invalid Product ID";
                    } else if (name.isEmpty()) {
                        reason = "Product name is empty";
                    } else if (productPrice.compareTo(BigDecimal.ZERO) <= 0) {
                        reason = "Price must be positive";
                    } else if (productStock < 0) {
                        reason = "Stock cannot be negative";
                    } else {

                        statement.setInt(1, productId);
                        statement.setString(2, name);
                        statement.setBigDecimal(3, productPrice);
                        statement.setInt(4, productStock);

                        statement.executeUpdate();
                        loaded++;

                        System.out.println("LOADED: " + name);
                    }

                } catch (NumberFormatException e) {
                    reason = "Invalid numeric data";
                } catch (SQLException e) {
                    reason = "Database load failed: " + e.getMessage();
                }

                if (!reason.isEmpty()) {
                    rejected++;
                    rejectedRows.add(
                        csv(id) + "," + csv(name) + ","
                        + csv(price) + "," + csv(stock) + ","
                        + csv(reason)
                    );

                    System.out.println("REJECTED: " + name + " - " + reason);
                }
            }
        }

        Path output = Path.of("etl-output");
        Files.createDirectories(output);

        Files.write(output.resolve("rejected-products.csv"), rejectedRows);

        System.out.println("\n========== ETL SUMMARY ==========");
        System.out.println("Records Loaded   : " + loaded);
        System.out.println("Records Rejected : " + rejected);
        System.out.println("Rejected Report  : etl-output/rejected-products.csv");
        System.out.println("ETL PROCESS COMPLETED");
    }

    private static String csv(String value) {
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
