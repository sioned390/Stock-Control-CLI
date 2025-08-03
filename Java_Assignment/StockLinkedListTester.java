 /**
 * Authtor: Sioned Owen
 * Date: 21/04/2025
 * Version: 1.0
 * Description: StockLinkedListTester performs unit testing on the StockLinkedList class.
 * It covers adding, updating, deleting, formatting, saving, and loading stock items.
 */
public class StockLinkedListTester {

    public static void main(String[] args) {
        // Create a new StockLinkedList instance
        StockList stockList = new StockLinkedList();

        System.out.println("***Stock List Tester***");
        System.out.println("Creating and adding items...\n");

        try {
            // Test 1: Adding items to the stock list
            StockItem item1 = new StockItem("Laptop", "A1001", 10, 999.99, 5);
            StockItem item2 = new StockItem("Mouse", "B1002", 20, 15.99, 10);
            StockItem item3 = new StockItem("Keyboard", "C1003", 5, 45.50, 6);

            stockList.addItem(item1);
            stockList.addItem(item2);
            stockList.addItem(item3);

            System.out.println("Items added successfully.");
            System.out.println(stockList.formatStockList());

            // Test 2: Adding a duplicate item
            System.out.println("\nTesting duplicate item addition:");
            try {
                stockList.addItem(item1); // Attempt to add an item with the same ID
            } catch (DuplicateItemException e) {
                System.out.println("Passed: " + e.getMessage());
            }

            // Test 3: Updating the price of an item
            System.out.println("\nTesting updateItemPrice for A1001:");
            stockList.updateItemPrice("A1001", 899.99); // Update price of item A1001
            System.out.println(stockList.formatStockList());

            // Test 4: Updating the quantity of an item
            System.out.println("\nTesting updateItemQuantity for B1002:");
            stockList.updateItemQuantity("B1002", 50); // Update quantity of item B1002
            System.out.println(stockList.formatStockList());

            // Test 5: Updating the reorder level of an item
            System.out.println("\nTesting updateReOrderLevel for C1003:");
            stockList.updateReOrderLevel("C1003", 10); // Update reorder level of item C1003
            System.out.println(stockList.formatStockList());

            // Test 6: Deleting an item
            System.out.println("\nTesting deleteItem for B1002:");
            stockList.deleteItem("B1002"); // Delete item B1002
            System.out.println("Item deleted.");
            System.out.println(stockList.formatStockList());

            // Test 7: Deleting a non-existent item
            System.out.println("\nTesting deleteItem for non-existent item:");
            try {
                stockList.deleteItem("Z9999"); // Attempt to delete a non-existent item
            } catch (ItemNotFoundException e) {
                System.out.println("Passed: " + e.getMessage());
            }

            // Test 8: Formatting the reorder list
            System.out.println("\nTesting formatReOrderList:");
            System.out.println(stockList.formatReOrderList());

            // Test 9: Saving stock data to a file
            System.out.println("\nSaving stock data...");
            stockList.saveStockData(); // Save the stock list to a file

            // Test 10: Clearing the list and reloading from the saved file
            System.out.println("\nClearing list and reloading...");
            StockList reloadedList = new StockLinkedList();
            reloadedList.loadStockData("stockdata.ser"); // Load stock data from the file
            System.out.println("Reloaded stock list:");
            System.out.println(reloadedList.formatStockList());

        } catch (Exception e) {
            // Catch any unexpected exceptions during testing
            System.err.println("Test failed: " + e.getMessage());
        }
    }
}

