import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductDAO {

    // Add product to database
    public boolean addProduct(Product product) {

        String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, product.getProductId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getCategory());
            ps.setInt(4, product.getQuantity());
            ps.setDouble(5, product.getCostPrice());
            ps.setDouble(6, product.getSellingPrice());
            ps.setString(7, product.getSupplierName());
            ps.setInt(8, product.getMinimumStock());
            ps.setInt(9, product.getDeliveryTime());

            ps.executeUpdate();
            return true;

        } catch (SQLException | NullPointerException e) {
            System.out.println("Error adding product: " + e.getMessage());
            return false;
        }
    }

    // Retrieve all products
    public ArrayList<Product> getAllProducts() {

        ArrayList<Product> list = new ArrayList<>();

        String sql = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Product product = new Product(
                    rs.getInt("product_id"),
                    rs.getString("name"),
                    rs.getString("category"),
                    rs.getInt("quantity"),
                    rs.getDouble("cost_price"),
                    rs.getDouble("selling_price"),
                    rs.getString("supplier_name"),
                    rs.getInt("min_stock"),
                    rs.getInt("delivery_time")
                );

                list.add(product);
            }

        } catch (SQLException | NullPointerException e) {
            System.out.println("Error retrieving products: " + e.getMessage());
        }

        return list;
    }

    // Search product by ID
    public Product getProductById(int id) {

        String sql = "SELECT * FROM products WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Product(
                        rs.getInt("product_id"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getInt("quantity"),
                        rs.getDouble("cost_price"),
                        rs.getDouble("selling_price"),
                        rs.getString("supplier_name"),
                        rs.getInt("min_stock"),
                        rs.getInt("delivery_time")
                    );
                }
            }

        } catch (SQLException | NullPointerException e) {
            System.out.println("Error searching product: " + e.getMessage());
        }

        return null;
    }

    // Update product details
   
public boolean updateProduct(Product product) {
    String sql = "UPDATE products SET name=?, category=?, quantity=?, " +
                 "cost_price=?, selling_price=?, supplier_name=?, " +
                 "min_stock=?, delivery_time=? WHERE product_id=?";
                 
                 try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, product.getProductName());
                    ps.setString(2, product.getCategory());
                    ps.setInt(3, product.getQuantity());
                    ps.setDouble(4, product.getCostPrice());
                    ps.setDouble(5, product.getSellingPrice());
                    ps.setString(6, product.getSupplierName());
                    ps.setInt(7, product.getMinimumStock());
                    ps.setInt(8, product.getDeliveryTime());
                    ps.setInt(9, product.getProductId());
                    
                    return ps.executeUpdate() > 0;
                } catch (SQLException | NullPointerException e) {
                    System.out.println("Error updating product: " + e.getMessage());
                    return false;
                }
            }

}