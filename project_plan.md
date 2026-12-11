# Stock Trading Platform - Project Plan

## Project: CodeAlpha_StockTradingPlatform
### Task 2 of 4 - CodeAlpha Java Programming Internship

## Implementation Phases

### Phase 1: Core Functionality (Estimated: 2-3 hours)
- [x] Create Stock.java data model with fields: symbol, name, price, shares, totalValue
- [x] Create StockTradingPlatform.java main application
- [x] Implement ArrayList<Stock> for portfolio storage
- [x] Add stock functionality with input validation
- [x] Display portfolio with formatted table
- [x] Remove stock by symbol
- [x] Basic menu loop (5 options)

### Phase 2: Enhanced Features (Estimated: 2-3 hours)
- [x] Gain/loss analysis with purchase price comparison
- [x] Highest and lowest price detection
- [x] Portfolio total value calculation
- [x] Input validation for prices and shares
- [x] formatted console output with ASCII boxes
- [x] Error handling for invalid inputs

### Phase 3: Polish and Documentation (Estimated: 1-2 hours)
- [x] Enhanced console formatting (ASCII-style, not Unicode)
- [x] Write project_plan.md with implementation phases
- [x] Write README.md with features, requirements, usage
- [x] Write .gitignore with standard Java patterns
- [x] Initialize Git repository
- [x] Test all features thoroughly

## Code Conventions
- **Package**: com.github.codealpha (all CodeAlpha projects)
- **Java**: JDK 8+ compatible
- **Formatting**: ASCII characters only (no Unicode box-drawing)
- **Output**: Clean, readable console formatting
- **Validation**: All user inputs validated (prices >= 0, shares >= 0)

## GitHub Repository Naming
- **Repo Name**: CodeAlpha_StockTradingPlatform
- **Format**: CodeAlpha_ProjectName (ProjectName with capitalized first letters, underscores instead of spaces)
- **URL**: https://github.com/Eshwar-B/CodeAlpha_StockTradingPlatform.git

## CodeAlpha Submission Checklist
- [ ] Repository uploaded to GitHub named: CodeAlpha_StockTradingPlatform
- [ ] Code compiles and runs successfully
- [ ] Console output is attractive and readable
- [ ] All features tested and working
- [ ] Project follows console-based (as desired) interface
- [ ] Source code includes proper OOP design (classes, objects, ArrayLists)
- [ ] GitHub repo contains: src/, project_plan.md, README.md, .gitignore

## Testing Plan
Test all 5 menu options:
1. **Add Stock** - Test with valid data, test validation (negative price, negative shares, invalid input)
2. **Display Portfolio** - Test with 0 stocks (empty message), test with 1 stock, test with multiple stocks
3. **Remove Stock** - Test removing existing stock, test removing non-existent stock
4. **Gain/Loss Analysis** - Test with purchase price below current (gain), above current (loss), equal to current (break-even)
5. **Exit** - Test program terminates cleanly

## Estimated Completion Time
- **Total**: 5-8 hours
- **Complexity**: Medium (requires OOP design, input validation, financial calculations)
- **Console Output**: Enhanced with ASCII formatting for attractive display

## Risks and Mitigations
| Risk | Mitigation |
|------|-----------|
| Input validation failures | Comprehensive try-catch blocks; validate before processing |
| Console formatting issues | Test on multiple terminal widths; use fixed-width formats |
| Git push authentication | Ensure GitHub SSH key or token configured before push |
| Compilation errors | Compile after each major feature; fix errors immediately |

## Success Criteria
- [ ] Program compiles with `javac` (exit code 0)
- [ ] Program runs with `java` (exit code 0)
- [ ] All 5 menu options function correctly
- [ ] Console output is attractive and readable (no broken characters)
- [ ] Input validation works for all user inputs
- [ ] GitHub repository initialized and pushed successfully