
import java.util.ArrayList;

public class SmartInventoryAnalysis {

    private ProductDAO productDAO = new ProductDAO();

    public void displayAnalysis() {

        ArrayList<Product> products = productDAO.getAllProducts();

        if (products.isEmpty()) {
            System.out.println("No products available for analysis.");
            return;
        }

        boolean lowStockFound = false;

        System.out.println("\n========== SMART INVENTORY ANALYSIS ==========");

        for (Product product : products) {

            if (product.getQuantity() <= product.getMinimumStock()) {

                lowStockFound = true;

                int targetStock = product.getMinimumStock() * 2;
                int reorderQuantity = targetStock - product.getQuantity();

                System.out.println("\nLOW STOCK ALERT!");
                System.out.println("Product ID       : " + product.getProductId());
                System.out.println("Product Name     : " + product.getProductName());
                System.out.println("Available Stock  : " + product.getQuantity());
                System.out.println("Minimum Stock    : " + product.getMinimumStock());
                System.out.println("Delivery Time    : " + product.getDeliveryTime() + " days");
                System.out.println("Suggested Order  : " + reorderQuantity + " units");

                System.out.println("---------------------------------------------");
            }
        }

        if (!lowStockFound) {
            System.out.println("\nGreat! All products have sufficient stock.");
        }

        System.out.println("\n========== ANALYSIS COMPLETED ==========");
    }
}
