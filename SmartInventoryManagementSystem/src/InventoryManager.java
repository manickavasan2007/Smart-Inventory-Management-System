import java.util.HashMap;
import java.util.Scanner;

public class InventoryManager {


    private HashMap<Integer, Product> products = new HashMap<>();

    private Scanner sc;

    private ProductDAO productDAO = new ProductDAO();

    public InventoryManager(Scanner sc) {
    this.sc = sc;

    // Load products from MySQL
    for (Product product : productDAO.getAllProducts()) {
        products.put(product.getProductId(), product);
    }

    System.out.println("Products loaded from database!");
}

   
    public void addProduct() {

        System.out.print("Enter Product ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (products.containsKey(id)) {
            System.out.println("Product ID already exists!");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Cost Price: ");
        double costPrice = Double.parseDouble(sc.nextLine());

        System.out.print("Enter Selling Price: ");
        double sellingPrice = Double.parseDouble(sc.nextLine());

        System.out.print("Enter Supplier Name: ");
        String supplier = sc.nextLine();

        System.out.print("Enter Minimum Stock Level: ");
        int minimumStock = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Supplier Delivery Time (days): ");
        int deliveryTime = Integer.parseInt(sc.nextLine());

        if (quantity < 0 || costPrice < 0 || sellingPrice < 0
                || minimumStock < 0 || deliveryTime < 0) {
            System.out.println("Values cannot be negative!");
            return;
        }

        Product product = new Product(
                id, name, category, quantity,
                costPrice, sellingPrice, supplier,
                minimumStock, deliveryTime
        );

        if (productDAO.addProduct(product)) {
            products.put(id, product);
            System.out.println("Product added successfully!");
        } else {
            System.out.println("Failed to add product!");
        }
    }
    
    public void viewProducts() {
        
        products.clear();
        for (Product product : productDAO.getAllProducts()) {
            products.put(product.getProductId(), product);
        }
        
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        
        System.out.println("\n========== PRODUCT LIST ==========");
        
        for (Product product : products.values()) {
            product.displayProduct();
        
        }
    
    }
    
    public void searchProduct() {
        System.out.print("Enter Product ID to search: ");
        int id = Integer.parseInt(sc.nextLine());
        Product product = productDAO.getProductById(id);
        if (product != null) {
            System.out.println("\nProduct Found:");
            product.displayProduct();
        } else {
            System.out.println("Product not found!");
        }
    }
    
    public void updateProduct() {
        
        System.out.print("Enter Product ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        Product product = productDAO.getProductById(id);
        if (product == null) {
            System.out.println("Product not found!");
            return;
        }
        System.out.print("Enter New Product Name: ");
        String name = sc.nextLine();
        
        System.out.print("Enter New Category: ");
        String category = sc.nextLine();
        
        System.out.print("Enter New Quantity: ");
        int quantity = Integer.parseInt(sc.nextLine());
        
        System.out.print("Enter New Cost Price: ");
        double costPrice = Double.parseDouble(sc.nextLine());
        
        System.out.print("Enter New Selling Price: ");
        double sellingPrice = Double.parseDouble(sc.nextLine());
        
        System.out.print("Enter New Supplier Name: ");
        String supplier = sc.nextLine();
        
        System.out.print("Enter New Minimum Stock: ");
        int minimumStock = Integer.parseInt(sc.nextLine());
        
        System.out.print("Enter New Delivery Time (days): ");
        int deliveryTime = Integer.parseInt(sc.nextLine());
        
        if (quantity < 0 || costPrice < 0 || sellingPrice < 0 || minimumStock < 0 || deliveryTime < 0) {
            System.out.println("Values cannot be negative!");
            return;
        }
        product.setProductName(name);
        product.setCategory(category);
        product.setQuantity(quantity);
        product.setCostPrice(costPrice);
        product.setSellingPrice(sellingPrice);
        product.setSupplierName(supplier);
        product.setMinimumStock(minimumStock);
        product.setDeliveryTime(deliveryTime);
        if (productDAO.updateProduct(product)) {
            products.put(id, product);
            System.out.println("Product updated successfully!");
        } else {
            System.out.println("Failed to update product!");
        }
    }

    



    public void productMenu() {

        int choice;

        do {
            System.out.println("\n========== PRODUCT MANAGEMENT ==========");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Back to Main Menu");
            System.out.println("========================================");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    viewProducts();
                    break;

                case 3:
                    searchProduct();
                    break;

                case 4:
                    updateProduct();
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
    public Product getProduct(int id) {
    return products.get(id);
}
}