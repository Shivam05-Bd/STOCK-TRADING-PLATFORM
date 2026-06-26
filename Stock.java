public class Stock {

    // Attributes
    private String symbol;
    private String companyName;
    private double price;

    // Constructor
    public Stock(String symbol, String companyName, double price) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.price = price;
    }

    // Getters
    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getPrice() {
        return price;
    }

    // Setter
    public void setPrice(double price) {
        this.price = price;
    }

    // Display Stock Information
    public void displayStock() {
        System.out.println("--------------------------------");
        System.out.println("Stock Symbol : " + symbol);
        System.out.println("Company Name : " + companyName);
        System.out.println("Current Price: ₹" + price);
        System.out.println("--------------------------------");
    }
}