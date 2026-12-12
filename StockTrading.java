
import java.util.*;

class Stock {
    String name;
    String symbol;
    double price;

    Stock(String name, String symbol, double price) {
        this.name = name;
        this.symbol = symbol;
        this.price = price;
    }

    void display() {
        System.out.println(symbol + " - " + name + " - Rs." + price);
    }
}

class User {
    String name;
    double balance;
    HashMap<String, Integer> portfolio = new HashMap<>();

    User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    void buyStock(Stock stock, int quantity) {
        double cost = stock.price * quantity;

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
        } else if (balance >= cost) {
            balance -= cost;
            portfolio.put(stock.symbol,
                portfolio.getOrDefault(stock.symbol, 0) + quantity);

            System.out.println("Stock purchased successfully!");
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    void sellStock(Stock stock, int quantity) {
        int owned = portfolio.getOrDefault(stock.symbol, 0);

        if (quantity <= 0) {
            System.out.println("Invalid quantity!");
        } else if (owned >= quantity) {
            balance += stock.price * quantity;
            portfolio.put(stock.symbol, owned - quantity);

            System.out.println("Stock sold successfully!");
        } else {
            System.out.println("Not enough stocks!");
        }
    }

    void showPortfolio(ArrayList<Stock> stocks) {
        double totalValue = 0;

        System.out.println("\n------ YOUR PORTFOLIO ------");

        for (Stock stock : stocks) {
            int quantity =
                portfolio.getOrDefault(stock.symbol, 0);

            if (quantity > 0) {
                double value = quantity * stock.price;
                totalValue += value;

                System.out.println(stock.symbol +
                    " Quantity: " + quantity +
                    " Value: Rs." + value);
            }
        }

        System.out.println("Available Balance: Rs." + balance);
        System.out.println("Stock Value: Rs." + totalValue);
        System.out.println("Total Portfolio Value: Rs." +
                           (balance + totalValue));
    }
}

public class StockTrading {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> stocks = new ArrayList<>();

        stocks.add(new Stock("Tata Motors", "TATA", 800));
        stocks.add(new Stock("Infosys", "INFY", 1500));
        stocks.add(new Stock("Reliance", "RELI", 2500));

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        User user = new User(name, 10000);

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING SYSTEM =====");
            System.out.println("1. Display Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks:");
                    for (Stock s : stocks) {
                        s.display();
                    }
                    break;

                case 2:
                    System.out.print("Enter stock symbol: ");
                    String buySymbol = sc.next().toUpperCase();

                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    boolean foundBuy = false;

                    for (Stock s : stocks) {
                        if (s.symbol.equals(buySymbol)) {
                            user.buyStock(s, buyQty);
                            foundBuy = true;
                            break;
                        }
                    }

                    if (!foundBuy)
                        System.out.println("Stock not found!");
                    break;

                case 3:
                    System.out.print("Enter stock symbol: ");
                    String sellSymbol = sc.next().toUpperCase();

                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    boolean foundSell = false;

                    for (Stock s : stocks) {
                        if (s.symbol.equals(sellSymbol)) {
                            user.sellStock(s, sellQty);
                            foundSell = true;
                            break;
                        }
                    }

                    if (!foundSell)
                        System.out.println("Stock not found!");
                    break;

                case 4:
                    user.showPortfolio(stocks);
                    break;

                case 5:
                    System.out.println("Thank you for using Stock Trading System!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
