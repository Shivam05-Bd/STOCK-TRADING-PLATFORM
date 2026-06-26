public class User {

    // Attributes
    private String name;
    private double balance;

    // Constructor
    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    // Getter
    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit Money
    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw Money
    public boolean withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient Balance.");
            return false;
        }

        balance -= amount;
        System.out.println("₹" + amount + " deducted successfully.");
        return true;
    }

    // Display User Details
    public void displayUserDetails() {

        System.out.println("\n========== USER DETAILS ==========");
        System.out.println("Name    : " + name);
        System.out.printf("Balance : ₹%.2f\n", balance);
        System.out.println("==================================");
    }
}