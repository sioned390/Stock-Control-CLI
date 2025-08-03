
 /**
 * Authtor: Sioned Owen
 * Date: 21/04/2025
 * Version: 1.0
 * Description:The StockListApp class serves as the entry point for the stock management application.
 * It initializes the stock list and launches the command-line interface (CLI) for user interaction.
 */
public class StockListApp {

    /*The main method initializes the stock list and starts the CLI menu.*/
  
    public static void main(String[] args) {
        // Create a new StockLinkedList instance to manage stock items
        StockList stockList = new StockLinkedList();

        // Initialize the CLI with the stock list and start the menu
        StockListCLI stockListcli = new StockListCLI(stockList);
        stockListcli.doMenu();
    }
}
