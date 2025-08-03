/**
 * Authtor: Sioned Owen
 * Date: 21/04/2025
 * Version: 1.0
 * Description: This is the class that tests the methods in the Stock item class .
 */

public class StockItemTester {

    public static void main(String[] args) {
        System.out.println("Testing StockItem Class\n");

        // Test 1: Default Constructor
        System.out.println("Test 1: Default Constructor");
        StockItem defaultItem = new StockItem();
        System.out.println("Expected: Default values");
        System.out.println("Actual: " + defaultItem.toString());
        System.out.println();

        // Test 2: Parameterized Constructor
        System.out.println("Test 2: Parameterized Constructor");
        StockItem item1 = new StockItem("Laptop", "LAP12", 10, 999.99, 5);
        System.out.println("Expected: StockItem[itemID=LAP12, itemDesc=Laptop, price=999.99, quantity=10, reOrderLevel=5]");
        System.out.println("Actual: " + item1.toString());
        System.out.println();

        // Test 3: Getters
        System.out.println("Test 3: Getters");
        System.out.println("Item Description: " + item1.getItemDesc());
        System.out.println("Item ID: " + item1.getItemID());
        System.out.println("Quantity: " + item1.getQuantity());
        System.out.println("Price: " + item1.getPrice());
        System.out.println("Reorder Level: " + item1.getReOrderLevel());
        System.out.println();

        // Test 4: Setters
        System.out.println("Test 4: Setters");
        item1.setQuantity(15);
        item1.setPrice(1200.50);
        item1.setReOrderLevel(8);
        System.out.println("Expected: StockItem[itemID=LAP12, itemDesc=Gaming Laptop, price=1200.5, quantity=15, reOrderLevel=8]");
        System.out.println("Actual: " + item1.toString());
        System.out.println();

        // Test 5: Format Method
        System.out.println("Test 5: Format Method");
        System.out.println("Formatted Output: " + item1.format());
        System.out.println();

        // Test 6: Validation for Item ID
        System.out.println("Test 6: Validation for Item ID");
        try {
            StockItem invalidItem = new StockItem("Invalid", "123", 10, 50.0, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Expected: Exception for invalid item ID");
            System.out.println("Actual: " + e.getMessage());
        }
        System.out.println();

        System.out.println("All tests completed.");
    }
}