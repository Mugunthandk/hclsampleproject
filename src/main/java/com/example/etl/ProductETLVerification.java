package com.example.etl;

import com.example.utilities.DatabaseUtils;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ProductETLVerification {

    public static void main(String[] args) throws Exception {

        ProductETL.main(args);

        System.out.println("\n===== DATABASE VERIFICATION =====");

        try (Connection con = DatabaseUtils.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(
                 "SELECT product_id, product_name, price, stock FROM products"
             )) {

            int count = 0;

            while (rs.next()) {
                System.out.println(
                    rs.getInt("product_id") + " | "
                    + rs.getString("product_name") + " | "
                    + rs.getBigDecimal("price") + " | "
                    + rs.getInt("stock")
                );
                count++;
            }

            System.out.println("Total Database Records: " + count);
        }
    }
}
