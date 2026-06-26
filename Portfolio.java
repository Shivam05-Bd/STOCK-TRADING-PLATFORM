import java.util.HashMap;
import java.util.Map;

public class Portfolio {

    // Stock Symbol -> Quantity
    private HashMap<String, Integer> holdings;

    // Total Investment Amount
    private double totalInvestment;

    // Constructor
    public Portfolio() {
        holdings = new HashMap<>();
        totalInvestment = 0;
    }

    // Buy Stock
    public void buyStock(User user, Stock stock, int quantity) {

        if (quantity <= 0) {
            System.out.println("Invalid Quantity!");
            return;
        }

        double totalCost = stock.getPrice() * quantity;

        if (user.withdraw(totalCost)) {

            holdings.put(
                    stock.getSymbol(),
                    holdings.getOrDefault(stock.getSymbol(), 0) + quantity);

            totalInvestment += totalCost;

            System.out.println("\nStock Purchased Successfully!");
            System.out.println(quantity + " shares of "
                    + stock.getSymbol() + " purchased.");
        }

    }

    // Sell Stock
    public void sellStock(User user, Stock stock, int quantity) {

        if (!holdings.containsKey(stock.getSymbol())) {

            System.out.println("You don't own this stock.");
            return;
        }

        int owned = holdings.get(stock.getSymbol());

        if (quantity > owned || quantity <= 0) {

            System.out.println("Invalid Quantity.");
            return;
        }

        double amount = stock.getPrice() * quantity;

        user.deposit(amount);

        if (owned == quantity) {
            holdings.remove(stock.getSymbol());
        } else {
            holdings.put(stock.getSymbol(), owned - quantity);
        }

        System.out.println("\nStock Sold Successfully!");
        System.out.println(quantity + " shares of "
                + stock.getSymbol() + " sold.");

    }

    // Display Portfolio
    public void displayPortfolio(Market market) {

        System.out.println("\n========== MY PORTFOLIO ==========");

        if (holdings.isEmpty()) {
            System.out.println("Portfolio is Empty.");
            return;
        }

        System.out.printf("%-12s %-10s %-12s\n",
                "SYMBOL", "QUANTITY", "PRICE");

        System.out.println("------------------------------------------");

        for (Map.Entry<String, Integer> entry : holdings.entrySet()) {

            Stock stock = market.searchStock(entry.getKey());

            if (stock != null) {

                System.out.printf("%-12s %-10d ₹%.2f\n",
                        stock.getSymbol(),
                        entry.getValue(),
                        stock.getPrice());
            }
        }

        System.out.println("------------------------------------------");
    }

    // Current Portfolio Value
    public double getCurrentValue(Market market) {

        double total = 0;

        for (Map.Entry<String, Integer> entry : holdings.entrySet()) {

            Stock stock = market.searchStock(entry.getKey());

            if (stock != null) {

                total += stock.getPrice() * entry.getValue();
            }
        }

        return total;
    }

    // Profit/Loss
    public void showProfitLoss(Market market) {

        double currentValue = getCurrentValue(market);

        System.out.println("\n========== PORTFOLIO REPORT ==========");

        System.out.printf("Investment     : ₹%.2f\n", totalInvestment);
        System.out.printf("Current Value  : ₹%.2f\n", currentValue);
        System.out.printf("Profit / Loss  : ₹%.2f\n",
                currentValue - totalInvestment);

        System.out.println("======================================");
    }

}