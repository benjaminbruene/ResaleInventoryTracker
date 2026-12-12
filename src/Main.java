import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        InventoryManager manager = new InventoryManager();
        if (!manager.loadInventory()) {
            System.out.println("Application stopped to protect inventory data.");
            scanner.close();
            return;
        }

        boolean running = true;

        while (running) {
            try {
                displayMenu();
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.println("Enter item id: ");
                        int itemId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Enter product name: ");
                        String productName = scanner.nextLine();
                        System.out.println("Enter purchase price: ");
                        double purchasePrice = scanner.nextDouble();
                        manager.addItem(itemId, productName, purchasePrice);
                        break;
                    case 2:
                        manager.displayInventory();
                        break;
                    case 3:
                        System.out.println("Enter product name: ");
                        String searchTerm = scanner.nextLine();
                        manager.searchInventory(searchTerm);
                        break;
                    case 4:
                        System.out.println("Enter item id: ");
                        int id = scanner.nextInt();
                        System.out.println("Enter sale price: ");
                        double sellItem = scanner.nextDouble();
                        manager.sellItem(id, sellItem);
                        break;
                    case 5:
                        manager.displayProfitSummary();
                        break;
                    case 6:
                        manager.saveInventory();
                        break;
                    case 7:
                        System.out.println("Enter item ID: ");
                        int deleteId = scanner.nextInt();
                        manager.deleteItem(deleteId);
                        break;
                    case 8:
                        System.out.println("Exiting application");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice");

                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine();
            }
        } // Closes while loop

        scanner.close();
    } // Closes main method

    public static void displayMenu() {
        System.out.println("================================\n" +
                "    RESALE INVENTORY TRACKER\n" +
                "================================");
        System.out.println("1. Add inventory item " );
        System.out.println("2. Display inventory");
        System.out.println("3. Search inventory");
        System.out.println("4. Record sale");
        System.out.println("5. View profit summary");
        System.out.println("6. Save inventory");
        System.out.println("7. Delete inventory item");
        System.out.println("8. Exit");
        System.out.println("================================\n");
        System.out.println("Enter your choice: ");
    }
}