import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    // Attributes
    private String transactionType;
    private String stockSymbol;
    private int quantity;
    private double price;
    private LocalDateTime dateTime;

    // Constructor
    public Transaction(String transactionType, String stockSymbol, int quantity, double price) {

        this.transactionType = transactionType;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
        this.price = price;
        this.dateTime = LocalDateTime.now();
    }

    // Getters
    public String getTransactionType() {
        return transactionType;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    // Display Transaction
    public void displayTransaction() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println("-----------------------------------------");
        System.out.println("Transaction : " + transactionType);
        System.out.println("Stock       : " + stockSymbol);
        System.out.println("Quantity    : " + quantity);
        System.out.printf("Price/Share : ₹%.2f%n", price);
        System.out.printf("Total Amount: ₹%.2f%n", price * quantity);
        System.out.println("Date & Time : " + dateTime.format(formatter));
        System.out.println("-----------------------------------------");
    }

    @Override
    public String toString() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        return transactionType + " | " +
                stockSymbol + " | Qty: " +
                quantity + " | Price: ₹" +
                String.format("%.2f", price) +
                " | Total: ₹" +
                String.format("%.2f", price * quantity) +
                " | " +
                dateTime.format(formatter);
    }
}