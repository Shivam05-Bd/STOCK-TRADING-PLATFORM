import java.util.ArrayList;
import java.util.Random;

public class Market {

    private ArrayList<Stock> stocks;

    // Constructor
    public Market() {
        stocks = new ArrayList<>();

        // Default Stocks
        stocks.add(new Stock("TCS", "Tata Consultancy Services", 3650.00));
        stocks.add(new Stock("INFY", "Infosys", 1580.00));
        stocks.add(new Stock("RELIANCE", "Reliance Industries", 2950.00));
        stocks.add(new Stock("HDFC", "HDFC Bank", 1760.00));
        stocks.add(new Stock("ITC", "ITC Limited", 470.00));
    }

    // Display All Stocks
    public void displayMarket() {

        System.out.println("\n========== STOCK MARKET ==========");

        System.out.printf("%-12s %-30s %-10s\n",
                "SYMBOL", "COMPANY", "PRICE");

        System.out.println("--------------------------------------------------------------");

        for (Stock stock : stocks) {

            System.out.printf("%-12s %-30s ₹%.2f\n",
                    stock.getSymbol(),
                    stock.getCompanyName(),
                    stock.getPrice());
        }

        System.out.println("--------------------------------------------------------------");
    }

    // Search Stock
    public Stock searchStock(String symbol) {

        for (Stock stock : stocks) {

            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }

        return null;
    }

    // Random Price Update
    public void updateMarketPrices() {

        Random random = new Random();

        for (Stock stock : stocks) {

            double change = -5 + (10 * random.nextDouble());

            double newPrice = stock.getPrice()
                    + (stock.getPrice() * change / 100);

            stock.setPrice(Math.round(newPrice * 100.0) / 100.0);
        }

        System.out.println("\nMarket prices updated successfully.");
    }

    // Getter
    public ArrayList<Stock> getStocks() {
        return stocks;
    }
}