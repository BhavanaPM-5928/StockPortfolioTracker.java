import java.util.HashMap;
import java.util.Scanner;

public class StockPortfolioTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Integer> portfolio = new HashMap<>();

        while (true) {

            System.out.println("\n===== STOCK PORTFOLIO TRACKER =====");
            System.out.println("1. Buy Stock");
            System.out.println("2. View Portfolio");
            System.out.println("3. Calculate Portfolio Value");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Stock Name: ");
                    String stock = sc.nextLine().toUpperCase();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    portfolio.put(
                        stock,
                        portfolio.getOrDefault(stock, 0) + qty
                    );

                    System.out.println("Stock Added Successfully!");
                    break;

                case 2:

                    if (portfolio.isEmpty()) {
                        System.out.println("Portfolio Empty!");
                    } else {

                        System.out.println("\nYour Holdings:");

                        for (String s : portfolio.keySet()) {
                            System.out.println(
                                s + " : " + portfolio.get(s) + " shares"
                            );
                        }
                    }
                    break;

                case 3:

                    double totalValue = 0;

                    for (String s : portfolio.keySet()) {

                        System.out.print(
                            "Enter Current Price of " + s + ": "
                        );

                        double price = sc.nextDouble();

                        totalValue +=
                            price * portfolio.get(s);
                    }

                    System.out.println(
                        "\nTotal Portfolio Value = ₹" +
                        totalValue
                    );

                    break;

                case 4:

                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}
