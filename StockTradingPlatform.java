import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class StockTradingPlatform {

    static class Stock {
        String symbol;
        double price;

        Stock(String symbol, double price) {
            this.symbol = symbol;
            this.price = price;
        }
    }

    static class Portfolio {
        Map<String, Integer> holdings = new HashMap<>();
        double cashBalance;

        Portfolio(double initialCash) {
            this.cashBalance = initialCash;
        }

        void addStock(String symbol, int quantity) {
            holdings.put(symbol, holdings.getOrDefault(symbol, 0) + quantity);
        }

        void removeStock(String symbol, int quantity) {
            int current = holdings.getOrDefault(symbol, 0);
            holdings.put(symbol, current - quantity);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Map<String, Stock> market = new HashMap<>();
        market.put("TCS", new Stock("TCS", 3500.0));
        market.put("INFY", new Stock("INFY", 1500.0));
        market.put("RELI", new Stock("RELI", 2500.0));
        market.put("HDFC", new Stock("HDFC", 1600.0));

        Portfolio portfolio = new Portfolio(100000.0);

        int choice;
        do {
            System.out.println("\n===== Stock Trading Platform =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewMarket(market);
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter stock symbol to buy (TCS/INFY/RELI/HDFC): ");
                    String buySymbol = sc.nextLine().toUpperCase();
                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();
                    buyStock(market, portfolio, buySymbol, buyQty);
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Enter stock symbol to sell: ");
                    String sellSymbol = sc.nextLine().toUpperCase();
                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();
                    sellStock(market, portfolio, sellSymbol, sellQty);
                    break;

                case 4:
                    viewPortfolio(market, portfolio);
                    break;

                case 5:
                    System.out.println("Exiting Stock Trading Platform. Bye!");
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
            }

        } while (choice != 5);

        sc.close();
    }

    static void viewMarket(Map<String, Stock> market) {
        System.out.println("\n--- Market Data ---");
        for (Stock s : market.values()) {
            System.out.println(s.symbol + " : Rs." + s.price);
        }
    }

    static void buyStock(Map<String, Stock> market, Portfolio portfolio, String symbol, int qty) {
        if (!market.containsKey(symbol)) {
            System.out.println("Invalid stock symbol!");
            return;
        }
        double cost = market.get(symbol).price * qty;
        if (cost > portfolio.cashBalance) {
            System.out.println("Insufficient balance! You have Rs." + portfolio.cashBalance);
            return;
        }
        portfolio.cashBalance -= cost;
        portfolio.addStock(symbol, qty);
        System.out.println("Bought " + qty + " shares of " + symbol + " for Rs." + cost);
    }

    static void sellStock(Map<String, Stock> market, Portfolio portfolio, String symbol, int qty) {
        int currentQty = portfolio.holdings.getOrDefault(symbol, 0);
        if (currentQty < qty) {
            System.out.println("You don't have enough shares to sell!");
            return;
        }
        double earning = market.get(symbol).price * qty;
        portfolio.cashBalance += earning;
        portfolio.removeStock(symbol, qty);
        System.out.println("Sold " + qty + " shares of " + symbol + " for Rs." + earning);
    }

    static void viewPortfolio(Map<String, Stock> market, Portfolio portfolio) {
        System.out.println("\n--- Your Portfolio ---");
        System.out.println("Cash Balance: Rs." + portfolio.cashBalance);
        double totalValue = portfolio.cashBalance;

        for (Map.Entry<String, Integer> entry : portfolio.holdings.entrySet()) {
            if (entry.getValue() > 0) {
                double stockValue = market.get(entry.getKey()).price * entry.getValue();
                System.out.println(entry.getKey() + " : " + entry.getValue() + " shares (Rs." + stockValue + ")");
                totalValue += stockValue;
            }
        }
        System.out.println("Total Portfolio Value: Rs." + totalValue);
    }
}