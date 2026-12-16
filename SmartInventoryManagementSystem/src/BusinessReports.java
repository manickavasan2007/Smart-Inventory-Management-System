
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BusinessReports {

    public void displayReports() {

        String productQuery =
                "SELECT COUNT(*) AS total_products, " +
                "COALESCE(SUM(quantity * cost_price), 0) AS inventory_value " +
                "FROM products";

        String salesQuery =
                "SELECT COUNT(*) AS total_sales, " +
                "COALESCE(SUM(quantity), 0) AS total_quantity_sold, " +
                "COALESCE(SUM(total), 0) AS total_revenue " +
                "FROM sales";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Unable to generate reports.");
                return;
            }

            System.out.println("\n========== BUSINESS REPORTS ==========");

            // Product Reports
            try (PreparedStatement ps = con.prepareStatement(productQuery);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("\n--- INVENTORY SUMMARY ---");
                    System.out.println("Total Products  : " +
                            rs.getInt("total_products"));

                    System.out.printf("Inventory Value : Rs. %.2f%n",
                            rs.getDouble("inventory_value"));
                }
            }

            // Sales Reports
            try (PreparedStatement ps = con.prepareStatement(salesQuery);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    System.out.println("\n--- SALES SUMMARY ---");
                    System.out.println("Total Sales       : " +
                            rs.getInt("total_sales"));

                    System.out.println("Total Quantity Sold: " +
                            rs.getInt("total_quantity_sold"));

                    System.out.printf("Total Revenue     : Rs. %.2f%n",
                            rs.getDouble("total_revenue"));
                }
            }

            System.out.println("\n======================================");
            System.out.println("Business Reports Generated Successfully!");

        } catch (SQLException e) {
            System.out.println("Error generating business reports!");
            e.printStackTrace();
        }
    }
}
