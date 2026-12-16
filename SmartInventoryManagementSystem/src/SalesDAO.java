
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class SalesDAO {

    // Record sale and reduce stock together
    public boolean recordSale(Product product, int quantity) {

        String updateStock =
            "UPDATE products SET quantity = quantity - ? " +
            "WHERE product_id = ? AND quantity >= ?";

        String insertSale =
            "INSERT INTO sales " +
            "(product_id, product_name, quantity, unit_price, total) " +
            "VALUES (?, ?, ?, ?, ?)";

        Connection con = null;

        try {

            con = DBConnection.getConnection();

            if (con == null) {
                return false;
            }

            // Start transaction
            con.setAutoCommit(false);

            // Reduce stock
            try (PreparedStatement ps = con.prepareStatement(updateStock)) {

                ps.setInt(1, quantity);
                ps.setInt(2, product.getProductId());
                ps.setInt(3, quantity);

                int rows = ps.executeUpdate();

                if (rows == 0) {
                    con.rollback();
                    System.out.println("Stock update failed!");
                    return false;
                }
            }

            // Save sale details
            double total = quantity * product.getSellingPrice();

            try (PreparedStatement ps = con.prepareStatement(insertSale)) {

                ps.setInt(1, product.getProductId());
                ps.setString(2, product.getProductName());
                ps.setInt(3, quantity);
                ps.setDouble(4, product.getSellingPrice());
                ps.setDouble(5, total);

                ps.executeUpdate();
            }

            // Complete transaction
            con.commit();

            return true;

        } catch (SQLException | NullPointerException e) {

            System.out.println("Error recording sale: " + e.getMessage());

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }

            return false;

        } finally {

            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // Retrieve sales history
    public ArrayList<Sale> getAllSales() {

        ArrayList<Sale> list = new ArrayList<>();

        String sql = "SELECT * FROM sales ORDER BY sale_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Sale sale = new Sale(
                    rs.getInt("sale_id"),
                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getInt("quantity"),
                    rs.getDouble("total")
                );

                list.add(sale);
            }

        } catch (SQLException | NullPointerException e) {
            System.out.println("Error retrieving sales: " + e.getMessage());
        }

        return list;
    }
}
