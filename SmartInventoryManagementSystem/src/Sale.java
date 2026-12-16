
public class Sale {

    private int saleId;
    private int productId;
    private String productName;
    private int quantitySold;
    private double totalAmount;

    public Sale(int saleId, int productId, String productName,
                int quantitySold, double totalAmount) {

        this.saleId = saleId;
        this.productId = productId;
        this.productName = productName;
        this.quantitySold = quantitySold;
        this.totalAmount = totalAmount;
    }

    public void displaySale() {

        System.out.println("--------------------------------");
        System.out.println("Sale ID       : " + saleId);
        System.out.println("Product ID    : " + productId);
        System.out.println("Product Name  : " + productName);
        System.out.println("Quantity Sold : " + quantitySold);
        System.out.println("Total Amount  : " + totalAmount);
        System.out.println("--------------------------------");
    }
}
