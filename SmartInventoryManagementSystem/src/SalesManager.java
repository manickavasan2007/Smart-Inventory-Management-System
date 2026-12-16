
import java.util.ArrayList;
import java.util.Scanner;

public class SalesManager {

    private ArrayList<Sale> sales = new ArrayList<>();
    private SalesDAO salesDAO = new SalesDAO();

    private InventoryManager inventory;
    private Scanner sc;

    private int saleCounter = 1;

    public SalesManager(InventoryManager inventory, Scanner sc) {
        this.inventory = inventory;
        this.sc = sc;
    }
    
    public void recordSale() {

    System.out.print("Enter Product ID: ");
    int productId = sc.nextInt();

    Product product = inventory.getProduct(productId);

    if (product == null) {
        System.out.println("Product not found!");
        return;
    }

    System.out.println("Product Name: " + product.getProductName());
    System.out.println("Available Stock: " + product.getQuantity());
    System.out.println("Selling Price: " + product.getSellingPrice());

    System.out.print("Enter Quantity Sold: ");
    int quantity = sc.nextInt();

    if (quantity <= 0) {
        System.out.println("Quantity must be greater than zero!");
        return;
    }

    if (quantity > product.getQuantity()) {
        System.out.println("Insufficient stock!");
        return;
    }

    double totalAmount = quantity * product.getSellingPrice();

    // Save sale and reduce stock in MySQL
    if (salesDAO.recordSale(product, quantity)) {

        // Update Java inventory after successful database transaction
        product.setQuantity(product.getQuantity() - quantity);

        System.out.println("\n========== SALE SUCCESSFUL ==========");
        System.out.println("Product: " + product.getProductName());
        System.out.println("Quantity Sold: " + quantity);
        System.out.println("Total Bill: Rs. " + totalAmount);
        System.out.println("Remaining Stock: " + product.getQuantity());

    } else {
        System.out.println("Sale failed! Please try again.");
    }
}


    // View sales history
    
public void viewSalesHistory() {

    sales = salesDAO.getAllSales();

    if (sales.isEmpty()) {
        System.out.println("No sales recorded yet.");
        return;
    }

    System.out.println("\n========== SALES HISTORY ==========");

    for (Sale sale : sales) {
        sale.displaySale();
    }
}

}
