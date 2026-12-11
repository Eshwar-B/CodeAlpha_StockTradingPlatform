package com.github.codealpha;

import java.util.ArrayList;
import java.util.Scanner;

public class StockTradingPlatform {
    private ArrayList<Stock> portfolio;
    private Scanner scanner;

    public StockTradingPlatform() {
        this.portfolio = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void addStock() {
        System.out.print("\nEnter stock symbol: ");
        String symbol = scanner.nextLine().trim().toUpperCase();

        System.out.print("Enter company name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter current price: ");
        double price = 0;
        try {
            price = Double.parseDouble(scanner.nextLine().trim());
            if (price < 0) {
                System.out.println("Error: Price cannot be negative. Setting to 0.");
                price = 0;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid price. Setting to 0.");
            price = 0;
        }

        System.out.print("Enter number of shares: ");
        int shares = 0;
        try {
            shares = Integer.parseInt(scanner.nextLine().trim());
            if (shares < 0) {
                System.out.println("Error: Shares cannot be negative. Setting to 0.");
                shares = 0;
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid shares. Setting to 0.");
            shares = 0;
        }

        Stock stock = new Stock(symbol, name, price, shares);
        portfolio.add(stock);
        System.out.println("\n✅ Stock added successfully!\n");
    }

    public void displayPortfolio() {
        if (portfolio.isEmpty()) {
            System.out.println("\n--- NO STOCKS IN PORTFOLIO ---\n");
            System.out.println("Add stocks first using option 1 from the menu\n");
            return;
        }

        // Calculate total portfolio value
        double totalValue = 0;
        for (Stock s : portfolio) {
            totalValue += s.getTotalValue();
        }

        // Find highest and lowest priced stocks
        Stock highest = portfolio.get(0);
        Stock lowest = portfolio.get(0);
        for (Stock s : portfolio) {
            if (s.getPrice() > highest.getPrice()) {
                highest = s;
            }
            if (s.getPrice() < lowest.getPrice()) {
                lowest = s;
            }
        }

        // Header
        System.out.println("\n" + "=".repeat(80));
        System.out.println("                      📈 STOCK TRADING PORTFOLIO 📈");
        System.out.println("=".repeat(80) + "\n");

        // Table header
        System.out.printf("%-10s %-25s %-10s %-8s %-12s %-15s%n",
                "Symbol", "Company Name", "Price", "Shares", "Total Value", "Change %");
        System.out.println("-".repeat(80));

        for (Stock s : portfolio) {
            System.out.printf("%-10s %-25s %-10.2f %-8d %-12.2f%n",
                    s.getSymbol(), s.getName(), s.getPrice(), s.getShares(), s.getTotalValue());
        }

        // Footer statistics
        System.out.println("-".repeat(80));
        System.out.printf("%-10s: %-7.2f%n", "Portfolio Total", totalValue);
        System.out.printf("%-10s: %-7.2f%n", "Highest Price", highest.getPrice());
        System.out.printf("%-10s: %-7.2f%n", "Lowest Price", lowest.getPrice());
        System.out.printf("%-10s: %d%n", "Total Stocks", portfolio.size());
        System.out.println("=".repeat(80) + "\n");
    }

    public void removeStock() {
        if (portfolio.isEmpty()) {
            System.out.println("\n--- NO STOCKS TO REMOVE ---\n");
            return;
        }

        System.out.print("Enter stock symbol to remove: ");
        String symbol = scanner.nextLine().trim().toUpperCase();

        boolean removed = false;
        for (int i = 0; i < portfolio.size(); i++) {
            if (portfolio.get(i).getSymbol().equals(symbol)) {
                portfolio.remove(i);
                System.out.println("\n✅ Stock removed successfully!\n");
                removed = true;
                break;
            }
        }

        if (!removed) {
            System.out.println("\n❌ Stock symbol not found in portfolio.\n");
        }
    }

    public void displayGainLoss() {
        if (portfolio.isEmpty()) {
            System.out.println("\n--- NO STOCKS TO ANALYZE ---\n");
            return;
        }

        System.out.print("Enter purchase price for comparison: ");
        double purchasePrice = 0;
        try {
            purchasePrice = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid price entered.\n");
            return;
        }

        System.out.println("\n" + "=".repeat(80));
        System.out.println("                 📊 GAIN/LOSS ANALYSIS 📊");
        System.out.println("=".repeat(80) + "\n");

        double totalInvested = 0;
        double currentTotal = 0;
        int positiveCount = 0;
        int negativeCount = 0;

        for (Stock s : portfolio) {
            double gainLoss = (s.getPrice() - purchasePrice) * s.getShares();
            double gainLossPercent = ((s.getPrice() - purchasePrice) / purchasePrice) * 100;
            totalInvested += purchasePrice * s.getShares();
            currentTotal += s.getTotalValue();

            if (gainLoss > 0) {
                positiveCount++;
            } else if (gainLoss < 0) {
                negativeCount++;
            }

            System.out.printf("%-10s %-25s%n", s.getSymbol(), s.getName());
            System.out.printf("  Purchase: $%-10.2f x %-6d shares%n", purchasePrice, s.getShares());
            System.out.printf("  Current:  $%-10.2f x %-6d shares%n", s.getPrice(), s.getShares());
            if (gainLoss >= 0) {
                System.out.printf("  ✅ Gain:   $%.2f (+%.2f%%)%n", gainLoss, gainLossPercent);
            } else {
                System.out.printf("  ❌ Loss:   $%.2f (%.2f%%)%n", gainLoss, gainLossPercent);
            }
            System.out.println();
        }

        double overallGainLoss = currentTotal - totalInvested;
        double overallGainLossPercent = ((currentTotal - totalInvested) / totalInvested) * 100;

        System.out.println("-".repeat(80));
        System.out.printf("  Total Invested: $%.2f%n", totalInvested);
        System.out.printf("  Current Value:  $%.2f%n", currentTotal);
        System.out.printf("  Overall:        $%.2f (%.2f%%)%n", overallGainLoss, overallGainLossPercent);
        System.out.printf("  Winners: %d  Losers: %d%n%n", positiveCount, negativeCount);
        System.out.println("=".repeat(80) + "\n");
    }

    public void menu() {
        int choice = 0;
        do {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("         � STOCK TRADING PLATFORM MENU �");
            System.out.println("=".repeat(50));
            System.out.println("1. Add Stock");
            System.out.println("2. Display Portfolio");
            System.out.println("3. Remove Stock");
            System.out.println("4. Gain/Loss Analysis");
            System.out.println("5. Exit");
            System.out.print("\nEnter your choice (1-5): ");
            
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
            } catch (Exception e) {
                scanner.nextLine(); // clear buffer
                System.out.println("\n❌ Invalid input! Please enter a number 1-5.\n");
                choice = 0; // reset choice to continue loop
                continue;
            }

            switch (choice) {
                case 1:
                    addStock();
                    break;
                case 2:
                    displayPortfolio();
                    break;
                case 3:
                    removeStock();
                    break;
                case 4:
                    displayGainLoss();
                    break;
                case 5:
                    System.out.println("\n" + "=".repeat(50));
                    System.out.println("       👋 Thank you for using Stock Trading Platform!");
                    System.out.println("=".repeat(50) + "\n");
                    break;
                default:
                    System.out.println("\n❌ Invalid choice! Please enter 1-5.\n");
            }
        } while (choice != 5);
    }

    public static void main(String[] args) {
        StockTradingPlatform platform = new StockTradingPlatform();
        platform.menu();
    }
}