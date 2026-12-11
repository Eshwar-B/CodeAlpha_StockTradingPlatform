# Stock Trading Platform - CodeAlpha Internship Project

## Project Overview
The **Stock Trading Platform** is a console-based Java application that allows users to manage a stock portfolio. Users can add stocks with symbol, company name, price, and number of shares; display the complete portfolio with total value calculations; remove stocks; and perform gain/loss analysis comparing current prices against purchase prices.

This is **Task 2** of 4 tasks from the CodeAlpha Java Programming Internship. This project demonstrates Java OOP concepts, ArrayLists, user input validation, and financial calculations.

## Task Requirements Met
- [x] Console-based interface (as desired per PDF)
- [x] Uses ArrayLists to store and manage stock data
- [x] Input validation for prices and shares
- [x] displays formatted console output
- [x] Calculates total portfolio value
- [x] Finds highest and lowest priced stocks
- [x] Gain/loss analysis feature
- [x] GitHub repo named: CodeAlpha_StockTradingPlatform

## Features
| Feature | Description |
|---------|-------------|
| **Add Stock** | Enter stock symbol, company name, price, and shares |
| **Display Portfolio** | View all stocks with formatted table and statistics |
| **Remove Stock** | Remove a stock by symbol |
| **Gain/Loss Analysis** | Compare current prices against purchase price |
| **Input Validation** | Validate prices (>=0) and shares (>=0) |
| **Portfolio Total** | Calculate total portfolio value |
| **High/Low Detection** | Identify highest and lowest priced stocks |

## Requirements
- **Java**: JDK 8 or higher
- **No external libraries** required - uses standard Java JDK

## Installation
```bash
# Navigate to project directory
cd D:\System Apps\Hermes\codealpha\stock_trading_platform

# Compile Java files
javac -d out src/com.github.codealpha/Stock.java src/com.github.codealpha/StockTradingPlatform.java

# Run the application
java -cp out com.github.codealpha.StockTradingPlatform
```

## Usage
```text
Stock Trading Platform Menu:
1. Add Stock - Enter stock symbol, company name, price, and number of shares
2. Display Portfolio - View all stocks in a formatted table with total value
3. Remove Stock - Remove a stock by entering its symbol
4. Gain/Loss Analysis - Compare current prices against purchase price
5. Exit - Exit the application

Choose an option (1-5):
```

## Project Structure
```
stock_trading_platform/
├── src/
│   └── com.github.codealpha/
│       ├── Stock.java          # Stock data model class
│       └── StockTradingPlatform.java  # Main CLI application
├── project_plan.md             # Project implementation plan
├── README.md                   # This file
└── .gitignore                  # Git ignore patterns
```

## Output Example
```
================================================================
                      📈 STOCK TRADING PORTFOLIO 📈
================================================================

Symbol    Company Name                  Price   Shares  Total Value      Change %
--------------------------------------------------------------------------------
AAPL      Apple Inc.                      150.00      10      1500.00         
GOOGL     Alphabet Inc.                   2800.00      5      14000.00         
MSFT      Microsoft Corp                  350.00      20      7000.00          
--------------------------------------------------------------------------------
Portfolio Total:     $22500.00
Highest Price:       $2800.00
Lowest Price:        $150.00
Total Stocks:        3
================================================================

================================================================
                 📊 GAIN/LOSS ANALYSIS 📊
================================================================

  Symbol: AAPL
  Purchase: $145.00 x 10 shares
  Current:  $150.00 x 10 shares
  ✅ Gain:   $50.00 (+3.45%)

  Symbol: GOOGL
  Purchase: $2700.00 x 5 shares
  Current:  $2800.00 x 5 shares
  ✅ Gain:   $500.00 (+18.52%)

  Symbol: MSFT
  Purchase: $340.00 x 20 shares
  Current:  $350.00 x 20 shares
  ❌ Loss:   $-200.00 (-11.76%)

  Total Invested: $15600.00
  Current Value:  $22500.00
  Overall:        $6900.00 (+44.23%)
  Winners: 2  Losers: 1
================================================================
```

## License
This project is created for CodeAlpha Java Programming Internship.