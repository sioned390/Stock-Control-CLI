/**
 * Authtor: Sioned Owen
 * Date: 21/04/2025
 * Version: 1.0
 * Description: A command-line interface (CLI) for managing a stock list.
 * This class provides options to add, delete, update, and view stock items.
 */
import java.util.Scanner ;
public class StockListCLI  {

    private StockList stockList = new StockLinkedList();
    private Scanner scanner = new Scanner(System.in);

    /**
     * Default constructor that initializes the CLI with a default stock list.
     */
    public StockListCLI() {
        // Default constructor
    }

    /**
     * Constructor that initializes the CLI with a given stock list.
     *
     * @param stockList The stock list to manage.
     */
    public StockListCLI(StockList stockList) {
        this.stockList = stockList;
    }

    /**
     * Displays the main menu and handles user input for various stock management operations.
     */
    public void doMenu() {
        while (true) {
            System.out.println("\n Stock List Main Menu ");
            System.out.println("************************");
            System.out.println("1. Add an Item");
            System.out.println("2. Delete an Item");
            System.out.println("3. Update Item Price");
            System.out.println("4. Update Item Quantity");
            System.out.println("5. Update Re-order Level");
            System.out.println("6. Print Stock List");
            System.out.println("7. Print Reorder List");
            System.out.println("8. Exit");
            System.out.print("Select option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> addItem();
                case 2 -> deleteItem();
                case 3 -> updateItemPrice();
                case 4 -> updateItemQuantity();
                case 5 -> updateReorderLevel();
                case 6 -> viewStockList();
                case 7 -> viewReorderList();
                case 8 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    /**
     * Prompts the user to add a new stock item to the list.
     * Validates the input and handles duplicate item exceptions.
     */
    private void addItem() {
        try {
            System.out.print("Enter item description: ");
            String desc = scanner.nextLine();
            System.out.print("Enter item ID: ");
            String id = scanner.nextLine();
            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();
            System.out.print("Enter price: ");
            double price = scanner.nextDouble();
            System.out.print("Enter reorder level: ");
            int reorderLevel = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            StockItem item = new StockItem(desc, id, quantity, price, reorderLevel);
            stockList.addItem(item);
            System.out.println("Item added successfully.");
        } catch (DuplicateItemException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Prompts the user to delete a stock item by its ID.
     * Handles exceptions if the item is not found.
     */
    private void deleteItem() {
        try {
            System.out.print("Enter item ID to delete: ");
            String id = scanner.nextLine();
            stockList.deleteItem(id);
            System.out.println("Item deleted successfully.");
        } catch (ItemNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /**
     * Prompts the user to update the price of a stock item by its ID.
     */
    private void updateItemPrice() {
        System.out.print("Enter item ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter new price: ");
        double price = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        stockList.updateItemPrice(id, price);
        System.out.println("Item price updated successfully.");
    }

    /**
     * Prompts the user to update the quantity of a stock item by its ID.
     */
    private void updateItemQuantity() {
        System.out.print("Enter item ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter new quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        stockList.updateItemQuantity(id, quantity);
        System.out.println("Item quantity updated successfully.");
    }

    /**
     * Prompts the user to update the reorder level of a stock item by its ID.
     */
    private void updateReorderLevel() {
        System.out.print("Enter item ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter new reorder level: ");
        int reorderLevel = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        stockList.updateReOrderLevel(id, reorderLevel);
        System.out.println("Reorder level updated successfully.");
    }

    /**
     * Displays the formatted stock list.
     */
    private void viewStockList() {
        System.out.println("\n=== Stock List ===");
        System.out.println(stockList.formatStockList());
    }

    /**
     * Displays the formatted reorder list.
     */
    private void viewReorderList() {
        System.out.println("\n=== Reorder List ===");
        System.out.println(stockList.formatReOrderList());
    }
}