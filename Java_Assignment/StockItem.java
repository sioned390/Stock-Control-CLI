
/**
 * Authtor: Sioned Owen
 * Date: 21/04/2025
 * Version: 1.0
 * Description: Represents an item in stock with details such as description, ID, quantity, price, and reorder level.
 * This class is immutable and ensures that the item ID is always a valid 5-character alphanumeric string.
 */
import java.io.Serializable;
public final class StockItem implements Serializable {
    private static final long serialVersionUID = 1L;
    private String itemDesc;
    private String itemID;
    private int quantity;
    private double price;
    private int reOrderLevel;

    /**
     * Default constructor that initializes the stock item with default values.
     * The default item ID is "123AB", which satisfies the validation criteria.
     */
    public StockItem() {
        itemDesc = "Default Item";
        itemID = "123AB";
        if (itemID == null || !itemID.matches("[A-Za-z0-9]{5}")) {
            throw new IllegalArgumentException("Item ID must be 5 alphanumeric characters.");
        }
        quantity = 0;
        price = 0.0;
        reOrderLevel = 0;
    }

    /**
     * Constructs a StockItem with the specified details.
     *
     * @param itemDesc     The description of the item.
     * @param itemID       The unique ID of the item (must be 5 alphanumeric characters).
     * @param quantity     The quantity of the item in stock.
     * @param price        The price of the item.
     * @param reOrderLevel The reorder level for the item.
     * @throws IllegalArgumentException if the item ID is null or not exactly 5 alphanumeric characters.
     */
    public StockItem(String itemDesc, String itemID, int quantity, double price, int reOrderLevel) {
        if (itemID == null || !itemID.matches("[A-Za-z0-9]{5}")) {
            throw new IllegalArgumentException("Item ID must be 5 alphanumeric characters.");
        }
        this.itemDesc = itemDesc;
        this.itemID = itemID;
        this.quantity = quantity;
        this.price = price;
        this.reOrderLevel = reOrderLevel;
    }

    /**
     * Gets the description of the item.
     *
     * @return The item description.
     */
    public String getItemDesc() {
        return itemDesc;
    }

    /**
     * Gets the unique ID of the item.
     *
     * @return The item ID.
     */
    public String getItemID() {
        return itemID;
    }

    /**
     * Gets the quantity of the item in stock.
     *
     * @return The quantity of the item.
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Gets the price of the item.
     *
     * @return The price of the item.
     */
    public double getPrice() {
        return price;
    }

    /**
     * Gets the reorder level for the item.
     *
     * @return The reorder level.
     */
    public int getReOrderLevel() {
        return reOrderLevel;
    }

    /**
     * Sets the price of the item.
     *
     * @param price The new price of the item.
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Sets the quantity of the item in stock.
     *
     * @param quantity The new quantity of the item.
     */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    /**
     * Sets the reorder level for the item.
     *
     * @param reOrderLevel The new reorder level.
     */
    public void setReOrderLevel(int reOrderLevel) {
        this.reOrderLevel = reOrderLevel;
    }

    /**
     * Returns a string representation of the stock item.
     *
     * @return A string containing the item ID, description, price, quantity, and reorder level.
     */
    @Override
    public String toString() {
        return "StockItem[itemID=" + itemID + ", itemDesc=" + itemDesc +
                ", price=" + price + ", quantity=" + quantity +
                ", reOrderLevel=" + reOrderLevel + "]";
    }

    /**
     * Formats the stock item details into a user-friendly string.
     *
     * @return A formatted string containing the item details.
     */
    public String format() {
        return String.format("ID: %s, Description: %s, Price: £%.2f, Quantity: %d, Reorder Level: %d",
                itemID, itemDesc, price, quantity, reOrderLevel);
    }
}