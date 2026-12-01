
import java.util.Scanner;

public class StockTradingPlatform {

    static String[] stocks = {"TCS", "Infosys", "Wipro"};
    static double[] prices = {1000, 800, 500};
    static int[] quantity = {0, 0, 0};

    static double balance = 10000;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Available Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewStocks();
                    break;

                case 2:
                    buyStock();
                    break;

                case 3:
                    sellStock();
                    break;

                case 4:
                    viewPortfolio();
                    break;

                case 5:
                    System.out.println("Thank you for using the platform!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }

    static void viewStocks() {

        System.out.println("\nAvailable Stocks:");

        for (int i = 0; i < stocks.length; i++) {
            System.out.println(
                (i + 1) + ". " + stocks[i] +
                " - Rs." + prices[i]
            );
        }
    }

    static void buyStock() {

        viewStocks();

        System.out.print("Enter stock number to buy: ");
        int stock = sc.nextInt();

        if (stock < 1 || stock > stocks.length) {
            System.out.println("Invalid stock number!");
            return;
        }

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        if (qty <= 0) {
            System.out.println("Quantity must be greater than zero!");
            return;
        }

        int index = stock - 1;
        double cost = prices[index] * qty;

        if (cost > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= cost;
            quantity[index] += qty;

            System.out.println("Stock purchased successfully!");
            System.out.println("Total cost: Rs." + cost);
            System.out.println("Remaining balance: Rs." + balance);
        }
    }

    static void sellStock() {

        viewPortfolio();

        System.out.print("Enter stock number to sell: ");
        int stock = sc.nextInt();

        if (stock < 1 || stock > stocks.length) {
            System.out.println("Invalid stock number!");
            return;
        }

        System.out.print("Enter quantity to sell: ");
        int qty = sc.nextInt();

        if (qty <= 0) {
            System.out.println("Quantity must be greater than zero!");
            return;
        }

        int index = stock - 1;

        if (qty > quantity[index]) {
            System.out.println("You do not own enough shares!");
        } else {
            double amount = prices[index] * qty;

            quantity[index] -= qty;
            balance += amount;

            System.out.println("Stock sold successfully!");
            System.out.println("Amount received: Rs." + amount);
            System.out.println("Current balance: Rs." + balance);
        }
    }

    static void viewPortfolio() {

        System.out.println("\n===== YOUR PORTFOLIO =====");

        double totalValue = 0;

        for (int i = 0; i < stocks.length; i++) {

            double value = quantity[i] * prices[i];
            totalValue += value;

            System.out.println(
                stocks[i] + " - " + quantity[i] +
                " shares - Rs." + value
            );
        }

        System.out.println("Available Balance: Rs." + balance);
        System.out.println("Total Stock Value: Rs." + totalValue);
        System.out.println("Total Portfolio Value: Rs." +
                           (balance + totalValue));
    }
}
