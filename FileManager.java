import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME = "transactions.txt";

    // Save Transaction History
    public static void saveTransactions(ArrayList<Transaction> transactions) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Transaction transaction : transactions) {
                writer.write(transaction.toString());
                writer.newLine();
            }

            System.out.println("Transaction history saved successfully.");

        } catch (IOException e) {
            System.out.println("Error while saving file.");
        }
    }

    // Load Transaction History
    public static void loadTransactions() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No previous transaction history found.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            System.out.println("\n========== TRANSACTION HISTORY ==========");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            System.out.println("=========================================");

        } catch (IOException e) {
            System.out.println("Error while reading file.");
        }
    }
}