import java.util.*;

// Class to represent a Stock
class Stock {
    String symbol;
    String name;
    double price;

    public Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return symbol + " - " + name + ": $" + price;
    }
}

// Class to manage the user’s Portfolio
class Portfolio {
    Map<String, Integer> holdings;
    double cash;

    public Portfolio() {
        this.holdings = new HashMap<>();
        this.cash = 10000.0; // Starting balance
    }

    public void buyStock(Stock stock, int quantity) {
        double totalCost = stock.price * quantity;
        if (cash >= totalCost) {
            holdings.put(stock.symbol, holdings.getOrDefault(stock.symbol, 0) + quantity);
            cash -= totalCost;
            System.out.println("✅ Bought " + quantity + " shares of " + stock.symbol);
        } else {
            System.out.println("❌ Insufficient funds!");
        }
    }

    public void sellStock(Stock stock, int quantity) {
        int owned = holdings.getOrDefault(stock.symbol, 0);
        if (owned >= quantity) {
            holdings.put(stock.symbol, owned - quantity);
            cash += stock.price * quantity;
            System.out.println("✅ Sold " + quantity + " shares of " + stock.symbol);
        } else {
            System.out.println("❌ Not enough shares to sell!");
        }
    }

    public void showPortfolio(Map<String, Stock> market) {
        System.out.println("\n📊 Portfolio:");
        System.out.println("Cash Balance: $" + cash);
        for (Map.Entry<String, Integer> entry : holdings.entrySet()) {
            String symbol = entry.getKey();
            int qty = entry.getValue();
            double value = market.get(symbol).price * qty;
            System.out.println(symbol + ": " + qty + " shares — Value: $" + value);
        }
    }
}

// ✅ Main class (renamed to "Main" for online compiler compatibility)
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Market Stocks
        Map<String, Stock> market = new HashMap<>();
        market.put("AAPL", new Stock("AAPL", "Apple Inc.", 170.25));
        market.put("GOOGL", new Stock("GOOGL", "Alphabet Inc.", 2800.50));
        market.put("AMZN", new Stock("AMZN", "Amazon Inc.", 3500.00));
        market.put("TSLA", new Stock("TSLA", "Tesla Inc.", 900.75));

        Portfolio user = new Portfolio();

        while (true) {
            System.out.println("\n--- STOCK TRADING PLATFORM ---");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("\n📈 Market Data:");
                for (Stock stock : market.values()) {
                    System.out.println(stock);
                }
            } else if (choice == 2) {
                System.out.print("Enter stock symbol to buy: ");
                String symbol = sc.next().toUpperCase();
                if (market.containsKey(symbol)) {
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    user.buyStock(market.get(symbol), qty);
                } else {
                    System.out.println("❌ Stock not found!");
                }
            } else if (choice == 3) {
                System.out.print("Enter stock symbol to sell: ");
                String symbol = sc.next().toUpperCase();
                if (market.containsKey(symbol)) {
                    System.out.print("Enter quantity: ");
                    int qty = sc.nextInt();
                    user.sellStock(market.get(symbol), qty);
                } else {
                    System.out.println("❌ Stock not found!");
                }
            } else if (choice == 4) {
                user.showPortfolio(market);
            } else if (choice == 5) {
                System.out.println("✅ Thank you for trading. Goodbye!");
                break;
            } else {
                System.out.println("❌ Invalid choice!");
            }
        }

        sc.close();
    }
}