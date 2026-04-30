# QMoney

QMoney is a **portfolio manager application** that calculates annualized stock returns. It reads a portfolio of stock trades from a JSON file, fetches historical price data from external APIs, computes annualized returns, and ranks stocks by performance.

## Core Business Rules

- Reads stock trades (symbol, quantity, purchaseDate) from a JSON file
- Fetches historical OHLCV (Open, High, Low, Close, Volume) data from Tiingo or AlphaVantage APIs
- Calculates:
  - `totalReturn = (closePrice - openPrice) / openPrice`
  - `annualizedReturn = (1 + totalReturn)^(1/years) - 1`
- Sorts and returns stocks ranked by annualized return (descending)

## Execution Flow

```
main(args) — args[0] = trades.json, args[1] = endDate
|
+-- PortfolioManagerApplication
|   +-- Reads trades.json from classpath
|   +-- Deserializes to PortfolioTrade[] using Jackson ObjectMapper
|   +-- Creates PortfolioManager via PortfolioManagerFactory
|
+-- PortfolioManagerFactory (Factory Pattern)
|   +-- Creates PortfolioManagerImpl with a StockQuotesService
|   +-- StockQuoteServiceFactory picks TiingoService or AlphavantageService
|
+-- PortfolioManagerImpl
|   +-- Iterates each PortfolioTrade
|   +-- For each trade, calls StockQuotesService.getStockQuote(symbol, startDate, endDate)
|   +-- Receives List<Candle> (common interface for both providers)
|   +-- Extracts opening price (first candle) and closing price (last candle)
|   +-- Calculates annualized return
|   +-- Sorts all results by annualized return (descending)
|   +-- Returns List<AnnualizedReturn>
|
+-- StockQuotesService (Strategy Pattern)
|   +-- TiingoService: calls https://api.tiingo.com/tiingo/daily/{symbol}/prices
|   +-- AlphavantageService: calls https://www.alphavantage.co/query
|   +-- Both return List<Candle> — different API formats, same interface
|
+-- Output: List<AnnualizedReturn> sorted descending
```

## Key Entities

| Layer | Class | Role |
|-------|-------|------|
| Entry Point | `PortfolioManagerApplication` | Main class, JSON parsing, orchestration |
| Factory | `PortfolioManagerFactory` | Creates PortfolioManagerImpl with dependencies |
| Factory | `StockQuoteServiceFactory` | Enum singleton, creates Tiingo/Alphavantage service |
| Service | `PortfolioManagerImpl` | Calculates annualized returns for each trade |
| Strategy | `TiingoService` | Fetches stock data from Tiingo API |
| Strategy | `AlphavantageService` | Fetches stock data from AlphaVantage API |
| Interface | `StockQuotesService` | Common contract for stock quote providers |
| Interface | `Candle` | Common contract for OHLCV data |
| DTO | `PortfolioTrade` | Input — symbol, quantity, purchaseDate, tradeType |
| DTO | `AnnualizedReturn` | Output — symbol, annualizedReturn, totalReturns |
| DTO | `TiingoCandle` | Tiingo API response mapped to Candle |
| DTO | `AlphavantageCandle` | AlphaVantage API response mapped to Candle |
| DTO | `TotalReturnsDto` | Intermediate — symbol + closingPrice for sorting |

## Design Patterns Used

- **Factory Pattern** — `PortfolioManagerFactory` and `StockQuoteServiceFactory` create service instances
- **Strategy Pattern** — `StockQuotesService` interface with `TiingoService` and `AlphavantageService` as interchangeable strategies
- **Singleton Pattern** — `StockQuoteServiceFactory` uses enum singleton (thread-safe)
- **Adapter Pattern** — `TiingoCandle` and `AlphavantageCandle` adapt different API response formats to a common `Candle` interface
- **DTO Pattern** — Separate objects for input (PortfolioTrade), output (AnnualizedReturn), and API data (Candle implementations)

## Technologies & Modules Used

### Core Framework
- **Spring Framework 5.3.18** — `RestTemplate` for making HTTP calls to stock APIs

### External APIs
- **Tiingo API** — primary stock data provider (date-filtered queries)
- **AlphaVantage API** — fallback provider (client-side date filtering)

### Libraries
- **Jackson 2.13.2** — JSON serialization/deserialization
- **Jackson JSR310 2.13.2** — `LocalDate` support for Jackson
- **Log4j2 2.12.1** — structured JSON logging to file
- **SLF4J 1.7.28** — logging facade

### Key Algorithms
- **Annualized Return Calculation** — `(1 + totalReturn)^(365/days) - 1`

### Testing
- **JUnit 5 (5.8.1)** — unit testing framework
- **Mockito 4.0.0** — mocking RestTemplate and StockQuotesService in tests

### Code Quality
- **Checkstyle** — code style enforcement

### Build Tool
- **Gradle** — build automation, Maven publishing configured
- **Java 11**

The application runs as a **CLI tool** (not a web server).
