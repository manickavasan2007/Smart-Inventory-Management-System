
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        InventoryManager inventory = new InventoryManager(sc);
        SalesManager salesManager = new SalesManager(inventory, sc);
        SmartInventoryAnalysis analysis = new SmartInventoryAnalysis();
        BusinessReports reports = new BusinessReports();

        int choice;

        do {
            System.out.println("\n==========================================");
            System.out.println("   SMART INVENTORY MANAGEMENT SYSTEM");
            System.out.println("==========================================");
            System.out.println("1. Product Management");
            System.out.println("2. Sales Management");
            System.out.println("3. Smart Inventory Analysis");
            System.out.println("4. Business Reports");
            System.out.println("5. Exit");
            System.out.println("==========================================");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    inventory.productMenu();
                    break;

                case 2:
                    int salesChoice;
                    do {
                        System.out.println("\n===== SALES MANAGEMENT =====");
                        System.out.println("1. Record Sale");
                        System.out.println("2. View Sales History");
                        System.out.println("3. Back to Main Menu");
                        System.out.print("Enter your choice: ");
                        salesChoice = sc.nextInt();
                        sc.nextLine();
                        switch (salesChoice) {
                            case 1:
                                salesManager.recordSale();
                                break;
                            case 2:
                                salesManager.viewSalesHistory();
                                break;
                            case 3:
                                System.out.println("Returning to Main Menu...");
                                break;
                            default:
                                System.out.println("Invalid choice!");
                            
                        }
                        
                    } while (salesChoice != 3);
                    break;
                    

                case 3:
                    analysis.displayAnalysis();
                    break;

                case 4:
                     reports.displayReports();
                     break;


                case 5:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
