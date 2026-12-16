
public class Product {

    private int productId;
    private String productName;
    private String category;
    private int quantity;
    private double costPrice;
    private double sellingPrice;
    private String supplierName;
    private int minimumStock;
    private int deliveryTime;

    public Product(int productId, String productName,
                   String category, int quantity,
                   double costPrice, double sellingPrice,
                   String supplierName, int minimumStock,
                   int deliveryTime) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.quantity = quantity;
        this.costPrice = costPrice;
        this.sellingPrice = sellingPrice;
        this.supplierName = supplierName;
        this.minimumStock = minimumStock;
        this.deliveryTime = deliveryTime;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getCostPrice() {
        return costPrice;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public int getMinimumStock() {
        return minimumStock;
    }

    public int getDeliveryTime() {
        return deliveryTime;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public void setCostPrice(double costPrice) {
        this.costPrice = costPrice;
    }
    public void setSellingPrice(double sellingPrice) {
        this.sellingPrice = sellingPrice;
    }
    
    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }
    public void setMinimumStock(int minimumStock) {
        this.minimumStock = minimumStock;
    }
    public void setDeliveryTime(int deliveryTime) {
        this.deliveryTime = deliveryTime;
    }


    public void displayProduct() {
        System.out.println("--------------------------------");
        System.out.println("Product ID     : " + productId);
        System.out.println("Product Name   : " + productName);
        System.out.println("Category       : " + category);
        System.out.println("Quantity       : " + quantity);
        System.out.println("Cost Price     : " + costPrice);
        System.out.println("Selling Price  : " + sellingPrice);
        System.out.println("Supplier       : " + supplierName);
        System.out.println("Minimum Stock  : " + minimumStock);
        System.out.println("Delivery Time  : " + deliveryTime + " days");
        System.out.println("--------------------------------");
    }
}
