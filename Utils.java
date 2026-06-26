public class Utils {

    // Print Section Header
    public static void printHeader(String title) {

        System.out.println();
        System.out.println("==========================================");
        System.out.println("        " + title.toUpperCase());
        System.out.println("==========================================");
    }

    // Print Line
    public static void printLine() {

        System.out.println("------------------------------------------");
    }

    // Print Success Message
    public static void success(String message) {

        System.out.println("✔ " + message);
    }

    // Print Error Message
    public static void error(String message) {

        System.out.println("✖ " + message);
    }

    // Print Welcome Message
    public static void welcome() {

        System.out.println("==========================================");
        System.out.println("      STOCK TRADING PLATFORM");
        System.out.println("==========================================");
    }

    // Print Exit Message
    public static void goodbye() {

        System.out.println();
        System.out.println("Thank You For Using Stock Trading Platform!");
        System.out.println("Visit Again!");
    }

}