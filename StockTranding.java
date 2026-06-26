import java.util.ArrayList;
import java.util.Scanner;

public class StockTranding {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Market market = new Market();
        User user = new User("Shivam", 100000);
        Portfolio portfolio = new Portfolio();

        ArrayList<Transaction> transactions = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("     STOCK TRADING PLATFORM");
            System.out.println("======================================");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Profit/Loss");
            System.out.println("6. View Balance");
            System.out.println("7. Update Market Prices");
            System.out.println("8. View Transaction History");
            System.out.println("9. Save Transaction History");
            System.out.println("10. Load Transaction History");
            System.out.println("0. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    market.displayMarket();
                    break;

                case 2:

                    System.out.print("Enter Stock Symbol : ");
                    String buySymbol = sc.next();

                    Stock buyStock = market.searchStock(buySymbol);

                    if (buyStock == null) {

                        System.out.println("Stock Not Found.");
                        break;
                    }

                    System.out.print("Enter Quantity : ");
                    int buyQty = sc.nextInt();

                    portfolio.buyStock(user, buyStock, buyQty);

                    transactions.add(
                            new Transaction(
                                    "BUY",
                                    buyStock.getSymbol(),
                                    buyQty,
                                    buyStock.getPrice()));

                    break;

                case 3:

                    System.out.print("Enter Stock Symbol : ");
                    String sellSymbol = sc.next();

                    Stock sellStock = market.searchStock(sellSymbol);

                    if (sellStock == null) {

                        System.out.println("Stock Not Found.");
                        break;
                    }

                    System.out.print("Enter Quantity : ");
                    int sellQty = sc.nextInt();

                    portfolio.sellStock(user, sellStock, sellQty);

                    transactions.add(
                            new Transaction(
                                    "SELL",
                                    sellStock.getSymbol(),
                                    sellQty,
                                    sellStock.getPrice()));

                    break;

                case 4:

                    portfolio.displayPortfolio(market);
                    break;

                case 5:

                    portfolio.showProfitLoss(market);
                    break;

                case 6:

                    user.displayUserDetails();
                    break;

                case 7:

                    market.updateMarketPrices();
                    break;

                case 8:

                    if (transactions.isEmpty()) {

                        System.out.println("No Transactions Yet.");
                    }
                    else {

                        System.out.println("\n========== TRANSACTIONS ==========");

                        for (Transaction t : transactions) {
                            System.out.println(t);
                        }
                    }

                    break;

                case 9:

                    FileManager.saveTransactions(transactions);
                    break;

                case 10:

                    FileManager.loadTransactions();
                    break;

                case 0:

                    FileManager.saveTransactions(transactions);

                    System.out.println("\nThank You For Using Stock Trading Platform.");
                    break;

                default:

                    System.out.println("Invalid Choice.");

            }

        } while (choice != 0);

        sc.close();
    }
}
