 /**
 * Authtor: Sioned Owen
 * Date: 21/04/2025
 * Version: 1.0
 * Description: Interface defining operations for a stock control system.
 * Includes methods for adding, updating, deleting, loading, saving,
 * and formatting stock items.
 */
public interface StockList {

    /**
     * Adds an item to the stock list.
     *
     * @param item The item to be added.
     * @throws DuplicateItemException If an item with the same ID already exists.
     */
    void addItem(StockItem item) throws DuplicateItemException;

    /**
     * Deletes an item from the stock list by ID.
     *
     * @param itemID The ID of the item to delete.
     * @throws ItemNotFoundException If the item does not exist in the list.
     */
    void deleteItem(String itemID) throws ItemNotFoundException;

    /**
     * Updates the price of a stock item.
     *
     * @param itemID The ID of the item to update.
     * @param price  The new price to assign.
     */
    void updateItemPrice(String itemID, double price);

    /**
     * Updates the quantity of a stock item.
     *
     * @param itemID  The ID of the item to update.
     * @param quantity The new quantity to assign.
     */
    void updateItemQuantity(String itemID, int quantity);

    /**
     * Updates the reorder level of a stock item.
     *
     * @param itemID        The ID of the item to update.
     * @param reOrderLevel  The new reorder level to assign.
     */
    void updateReOrderLevel(String itemID, int reOrderLevel);

    /**
     * Returns a formatted string representation of the full stock list.
     *
     * @return Formatted string of stock list.
     */
    String formatStockList();

    /**
     * Returns a formatted string of stock items that need to be reordered.
     * These are items where quantity < reorder level.
     *
     * @return Formatted string of reorder list.
     */
    String formatReOrderList();

    /**
     * Loads stock data from a ser file.
     *
     * @param filePath to the serialized stock data.
     */
    void loadStockData(String filePath);

    /**
     * Saves stock data to a file using object streams.
     */
    void saveStockData();
}
