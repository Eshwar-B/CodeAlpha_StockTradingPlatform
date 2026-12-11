package com.github.codealpha;

public class Stock {
    private String symbol;
    private String name;
    private double price;
    private int shares;
    private double totalValue;

    public Stock() {
        this.symbol = "";
        this.name = "";
        this.price = 0.0;
        this.shares = 0;
        this.totalValue = 0.0;
    }

    public Stock(String symbol, String name, double price, int shares) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
        this.shares = shares;
        this.totalValue = price * shares;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
        this.totalValue = price * shares;
    }

    public int getShares() {
        return shares;
    }

    public void setShares(int shares) {
        this.shares = shares;
        this.totalValue = price * shares;
    }

    public double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(double totalValue) {
        this.totalValue = totalValue;
    }

    @Override
    public String toString() {
        return String.format("%-10s %-25s %-10.2f %-6d %-12.2f", symbol, name, price, shares, totalValue);
    }
}