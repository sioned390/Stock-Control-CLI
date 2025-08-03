/**
 * Authtor: Sioned Owen
 * Date: 21/04/2025
 * Version: 1.0
 * Description: StockLinkedList is a linked list-based implementation of the StockList interface.
 * It manages a collection of StockItem objects and provides operations to modify,
 * display, and persist stock data.
 */

import java.io.*;
import java.util.LinkedList;

public class StockLinkedList implements StockList {
        private boolean isModified = false;

    /**
     * Adds a new stock item to the list if the ID is unique.
     *
     * @param item The stock item to add.
     * @throws DuplicateItemException If an item with the same ID already exists.
     */


    private  LinkedList<StockItem> stockItems = new LinkedList<>();

        @Override
    public void addItem(StockItem item) throws DuplicateItemException {
        for (StockItem existing : stockItems) {
            if (existing.getItemID().equals(item.getItemID())) {
                throw new DuplicateItemException("Item already exists.");
            }
        }
        stockItems.add(item);
         isModified = true;
    }

        @Override
    public void deleteItem(String itemID) throws ItemNotFoundException {
        boolean removed = stockItems.removeIf(item -> item.getItemID().equals(itemID));
        if (!removed) {
            throw new ItemNotFoundException("Item not found.");
        }
         isModified = true;
    }

        @Override
    public void updateItemPrice(String itemID, double price) {
        for (StockItem item : stockItems) {
            if (item.getItemID().equals(itemID)) {
                item.setPrice(price);
                return;
            }
        } isModified = true;
    }

        @Override
    public void updateItemQuantity(String itemID, int quantity) {
        for (StockItem item : stockItems) {
            if (item.getItemID().equals(itemID)) {
                item.setQuantity(quantity);
                return;
            }
        } isModified = true;
    }

        @Override
    public void updateReOrderLevel(String itemID, int reOrderLevel) {
        for (StockItem item : stockItems) {
            if (item.getItemID().equals(itemID)) {
                item.setReOrderLevel(reOrderLevel);
                return;
            }
        } isModified = true;
    }

@Override
public String formatStockList() {
    StringBuilder sb = new StringBuilder();
    sb.append(String.format("%-6s %-20s %8s %6s %15s%n", 
        "ItemID", "Description", "Price", "Qty", "Re-Order Level"));
    sb.append(String.format("%-6s %-20s %8s %6s %15s%n", 
        "------", "--------------------", "--------", "------", "---------------"));

    for (StockItem item : stockItems) {
        sb.append(String.format("%-6s %-20s %8.2f %6d %15d%n",
            item.getItemID(), item.getItemDesc(), item.getPrice(),
            item.getQuantity(), item.getReOrderLevel()));
    }
    return sb.toString();
}

@Override
public String formatReOrderList() {
    StringBuilder sb = new StringBuilder();
    sb.append(String.format("%-6s %-20s %8s %6s %15s%n", 
        "ItemID", "Description", "Price", "Qty", "Re-Order Level"));
    sb.append(String.format("%-6s %-20s %8s %6s %15s%n", 
        "------", "--------------------", "--------", "------", "---------------"));

    for (StockItem item : stockItems) {
        if (item.getQuantity() < item.getReOrderLevel()) {
            sb.append(String.format("%-6s %-20s %8.2f %6d %15d%n",
                item.getItemID(), item.getItemDesc(), item.getPrice(),
                item.getQuantity(), item.getReOrderLevel()));
        }
    }
    return sb.toString();
}



 @Override
    public void saveStockData() {
        if (!isModified) return;

        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("stockdata.ser"))) {
            out.writeObject(stockItems);
            isModified = false;
            System.out.println("Stock data saved to stockdata.ser");
        } catch (IOException e) {
            System.err.println("Error saving stock data: " + e.getMessage());
        }
    }

    @Override
    public void loadStockData(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            stockItems = (LinkedList<StockItem>) in.readObject();
            isModified = false;
            System.out.println("Stock data loaded from " + filename);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading stock data: " + e.getMessage());
        }
    }
}