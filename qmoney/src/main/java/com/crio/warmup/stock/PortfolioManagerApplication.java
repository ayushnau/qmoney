
package com.crio.warmup.stock;


import com.crio.warmup.stock.dto.*;
import com.crio.warmup.stock.log.UncaughtExceptionHandler;
import com.fasterxml.jackson.databind.JsonNode;
import com.crio.warmup.stock.portfolio.PortfolioManager;
import com.crio.warmup.stock.portfolio.PortfolioManagerFactory;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.logging.Logger;
import org.apache.logging.log4j.ThreadContext;
import org.springframework.web.client.RestTemplate;
import java.util.ArrayList;
import com.crio.warmup.stock.dto.PortfolioTrade;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.logging.log4j.ThreadContext;
import org.springframework.web.client.RestTemplate;


public class PortfolioManagerApplication {

  public static RestTemplate restTemplate = new RestTemplate();
  public static PortfolioManager portfolioManager = PortfolioManagerFactory.getPortfolioManager(restTemplate);



  // TODO: CRIO_TASK_MODULE_JSON_PARSING
  // Task:
  // - Read the json file provided in the argument[0], The file is available in the classpath.
  // - Go through all of the trades in the given file,
  // - Prepare the list of all symbols a portfolio has.
  // - if "trades.json" has trades like
  // [{ "symbol": "MSFT"}, { "symbol": "AAPL"}, { "symbol": "GOOGL"}]
  // Then you should return ["MSFT", "AAPL", "GOOGL"]
  // Hints:
  // 1. Go through two functions provided - #resolveFileFromResources() and #getObjectMapper
  // Check if they are of any help to you.
  // 2. Return the list of all symbols in the same order as provided in json.

  // Note:
  // 1. There can be few unused imports, you will need to fix them to make the build pass.
  // 2. You can use "./gradlew build" to check if your code builds successfully.

  public static List<String> mainReadFile(String[] args) throws IOException, URISyntaxException {
    ObjectMapper obj = getObjectMapper();
    PortfolioTrade[] trades =
        obj.readValue(resolveFileFromResources(args[0]), PortfolioTrade[].class);

    List<String> lst = new ArrayList<>();
    for (PortfolioTrade tde : trades) {
      lst.add(tde.getSymbol());
    }
    // https://chatgpt.com/share/68e22430-e788-8008-b2bb-c1cbd0e161b5
    return lst;
  }

  public static String getToken() {
    return "1dcd507ff980062dfd4b8e493577b9bc93f841bb";
    // return "0f5c3184eb3633454192c5015cd6a62766e250da";
  }



  // TODO: CRIO_TASK_MODULE_CALCULATIONS
  // Now that you have the list of PortfolioTrade and their data, calculate annualized returns
  // for the stocks provided in the Json.
  // Use the function you just wrote #calculateAnnualizedReturns.
  // Return the list of AnnualizedReturns sorted by annualizedReturns in descending order.

  // Note:
  // 1. You may need to copy relevant code from #mainReadQuotes to parse the Json.
  // 2. Remember to get the latest quotes from Tiingo API.



  // TODO: CRIO_TASK_MODULE_REST_API
  // Find out the closing price of each stock on the end_date and return the list
  // of all symbols in ascending order by its close value on end date.

  // Note:
  // 1. You may have to register on Tiingo to get the api_token.
  // 2. Look at args parameter and the module instructions carefully.
  // 2. You can copy relevant code from #mainReadFile to parse the Json.
  // 3. Use RestTemplate#getForObject in order to call the API,
  // and deserialize the results in List<Candle>



  private static void printJsonObject(Object object) throws IOException {
    Logger logger = Logger.getLogger(PortfolioManagerApplication.class.getCanonicalName());
    ObjectMapper mapper = new ObjectMapper();
    logger.info(mapper.writeValueAsString(object));
  }

  private static File resolveFileFromResources(String filename) throws URISyntaxException {
    return Paths.get(Thread.currentThread().getContextClassLoader().getResource(filename).toURI())
        .toFile();
  }


  private static ObjectMapper getObjectMapper() {
    ObjectMapper objectMapper = new ObjectMapper();
    objectMapper.registerModule(new JavaTimeModule());
    return objectMapper;
  }


  // TODO: CRIO_TASK_MODULE_JSON_PARSING
  // Follow the instructions provided in the task documentation and fill up the correct values for
  // the variables provided. First value is provided for your reference.
  // A. Put a breakpoint on the first line inside mainReadFile() which says
  // return Collections.emptyList();
  // B. Then Debug the test #mainReadFile provided in PortfoliomanagerApplicationTest.java
  // following the instructions to run the test.
  // Once you are able to run the test, perform following tasks and record the output as a
  // String in the function below.
  // Use this link to see how to evaluate expressions -
  // https://code.visualstudio.com/docs/editor/debugging#_data-inspection
  // 1. evaluate the value of "args[0]" and set the value
  // to the variable named valueOfArgument0 (This is implemented for your reference.)
  // 2. In the same window, evaluate the value of expression below and set it
  // to resultOfResolveFilePathArgs0
  // expression ==> resolveFileFromResources(args[0])
  // 3. In the same window, evaluate the value of expression below and set it
  // to toStringOfObjectMapper.
  // You might see some garbage numbers in the output. Dont worry, its expected.
  // expression ==> getObjectMapper().toString()
  // 4. Now Go to the debug window and open stack trace. Put the name of the function you see at
  // second place from top to variable functionNameFromTestFileInStackTrace
  // 5. In the same window, you will see the line number of the function in the stack trace window.
  // assign the same to lineNumberFromTestFileInStackTrace
  // Once you are done with above, just run the corresponding test and
  // make sure its working as expected. use below command to do the same.
  // ./gradlew test --tests PortfolioManagerApplicationTest.testDebugValues

  public static List<String> debugOutputs() {

    String valueOfArgument0 = "trades.json";

    // Resolved file path
    String resultOfResolveFilePathArgs0 = "";
    try {
        resultOfResolveFilePathArgs0 = resolveFileFromResources(valueOfArgument0).toString();
    } catch (Exception e) {
        resultOfResolveFilePathArgs0 = "Error: " + e.getMessage();
    }

    // ObjectMapper
    ObjectMapper mapper = getObjectMapper();
    String toStringOfObjectMapper = mapper.toString();

    // Find mainReadFile in stack trace
     // Hardcode based on manual debug result as per instructions
    String functionNameFromTestFileInStackTrace = "mainReadFile"; // <-- YOU SAW THIS IN DEBUG
    String lineNumberFromTestFileInStackTrace = "78";  

    return Arrays.asList(
            valueOfArgument0,
            resultOfResolveFilePathArgs0,
            toStringOfObjectMapper,
            functionNameFromTestFileInStackTrace,
            lineNumberFromTestFileInStackTrace
    );
}



  public static List<TotalReturnsDto> mainReadQuotesHelper(String[] args,
      List<PortfolioTrade> trades) throws IOException, URISyntaxException {
    RestTemplate restTemplate = new RestTemplate();
    List<TotalReturnsDto> tests = new ArrayList<>();

    LocalDate date = LocalDate.parse(args[1]);
    for (PortfolioTrade t : trades) { // local trades pojo objects.
      String uri = prepareUrl(t, date, getToken());

      TiingoCandle[] results = restTemplate.getForObject(uri, TiingoCandle[].class); // tingocancdle
                                                                                     // pojo
                                                                                     // objects.
      if (results != null) {
        tests.add(new TotalReturnsDto(t.getSymbol(), results[results.length - 1].getClose()));
      }
    }
    return tests;
  }


  // Note:
  // Remember to confirm that you are getting same results for annualized returns as in Module 3.
  public static List<String> mainReadQuotes(String[] args) throws IOException, URISyntaxException {
    ObjectMapper objectMapper = getObjectMapper();
    List<PortfolioTrade> trades = Arrays.asList( // these are local trades pojo objects.
        objectMapper.readValue(resolveFileFromResources(args[0]), PortfolioTrade[].class));



    List<TotalReturnsDto> sortedByValue = mainReadQuotesHelper(args, trades);
    Collections.sort(sortedByValue, TotalReturnsDto.closingComparator);

    List<String> stocks = new ArrayList<>();
    for (TotalReturnsDto trd : sortedByValue) {
      stocks.add(trd.getSymbol());
    }
    return stocks;
  }

  // TODO:
  // After refactor, make sure that the tests pass by using these two commands
  // ./gradlew test --tests PortfolioManagerApplicationTest.readTradesFromJson
  // ./gradlew test --tests PortfolioManagerApplicationTest.mainReadFile
  public static List<PortfolioTrade> readTradesFromJson(String filename)
      throws IOException, URISyntaxException {
    PortfolioTrade[] ptrade;
    ObjectMapper obj = getObjectMapper();
    ptrade = obj.readValue(resolveFileFromResources(filename), PortfolioTrade[].class);
    return Arrays.asList(ptrade);
  }


  // TODO:
  // Build the Url using given parameters and use this function in your code to cann the API.
  public static String prepareUrl(PortfolioTrade trade, LocalDate endDate, String token) {
    return "https://api.tiingo.com/tiingo/daily/" + trade.getSymbol() + "/prices?startDate="
        + trade.getPurchaseDate().toString() + "&endDate=" + endDate + "&token=" + token;
  }

  // TODO:
  // Ensure all tests are passing using below command
  // ./gradlew test --tests ModuleThreeRefactorTest
  static Double getOpeningPriceOnStartDate(List<Candle> candles) {
    // get the first date and get the opening price of that.
    Candle firstDate = candles.get(0);
    for (Candle c : candles) {
      if (c.getDate().isBefore(firstDate.getDate())) {
        firstDate = c;
      }
    }
    return firstDate.getOpen();
  }


  public static Double getClosingPriceOnEndDate(List<Candle> candles) {
    Candle latest = candles.get(0); // assume first as latest initially
    for (Candle c : candles) {
      if (c.getDate().isAfter(latest.getDate())) {
        latest = c;
      }
    }
    return latest.getClose();


    // another apporach of doing this is this
    // return candles.stream()
    // .max(Comparator.comparing(Candle::getDate)) // find candle with latest date
    // .map(Candle::getClose) // return its closing price
    // .orElse(null);
  }


  public static List<Candle> fetchCandles(PortfolioTrade trade, LocalDate endDate, String token) {
    String url = prepareUrl(trade, endDate, token);
    RestTemplate restTemplate = new RestTemplate();
    TiingoCandle[] candles = restTemplate.getForObject(url, TiingoCandle[].class);
    String url2 = prepareUrl(trade, endDate, token);
    return Arrays.asList(candles);
  }

  public static List<AnnualizedReturn> mainCalculateSingleReturn(String[] args)
      throws IOException, URISyntaxException {
    // i have file and date.
    List<AnnualizedReturn> annualizedReturns = new ArrayList<>();
    ObjectMapper obj = getObjectMapper();
    PortfolioTrade[] trades =
        obj.readValue(resolveFileFromResources(args[0]), PortfolioTrade[].class);
    for (PortfolioTrade trade : trades) {
      LocalDate date = LocalDate.parse(args[1]);
      // String url = prepareUrl(trade, date, getToken());
      // RestTemplate restTemplate = new RestTemplate();
      // TiingoCandle[] candles = restTemplate.getForObject(url, TiingoCandle[].class);
      annualizedReturns.add(getAnnualizedReturn(trade, date));


    }
    Comparator<AnnualizedReturn> sortByAnnReturn =
        Comparator.comparing(AnnualizedReturn::getAnnualizedReturn).reversed();
    Collections.sort(annualizedReturns, sortByAnnReturn);
    return annualizedReturns;
  }

  public static AnnualizedReturn getAnnualizedReturn(PortfolioTrade trade, LocalDate endLocalDate)
      throws IOException {
    String ticker = trade.getSymbol();
    LocalDate startLocalDate = trade.getPurchaseDate();

    if (startLocalDate.compareTo(endLocalDate) >= 0) {
      throw new RuntimeException("End date must be after purchase date");
    }

    String url = String.format(
        "https://api.tiingo.com/tiingo/daily/%s/prices?startDate=%s&endDate=%s&token=%s", ticker,
        startLocalDate, endLocalDate, getToken());

    RestTemplate restTemplate = new RestTemplate();
    String jsonString = restTemplate.getForObject(url, String.class);

    // Map JSON manually to Candle interface using anonymous class
    ObjectMapper mapper = new ObjectMapper();
    JsonNode root = mapper.readTree(jsonString);

    List<Candle> candles = new ArrayList<>();
    for (JsonNode node : root) {
      Candle candle = new Candle() {
        @Override
        public Double getOpen() {
          return node.get("open").asDouble();
        }

        @Override
        public Double getClose() {
          return node.get("close").asDouble();
        }

        @Override
        public Double getHigh() {
          return node.get("high").asDouble();
        }

        @Override
        public Double getLow() {
          return node.get("low").asDouble();
        }

        @Override
        public LocalDate getDate() {
          return LocalDate.parse(node.get("date").asText());
        }
      };
      candles.add(candle);
    }

    if (!candles.isEmpty()) {
      Candle first = candles.get(0);
      Candle last = candles.get(candles.size() - 1);

      Double buyPrice = first.getOpen();
      Double sellPrice = last.getClose();

      return calculateAnnualizedReturns(endLocalDate, trade, buyPrice, sellPrice);
    } else {
      return new AnnualizedReturn(ticker, Double.NaN, Double.NaN);
    }
  }


  // TODO: CRIO_TASK_MODULE_CALCULATIONS
  // Return the populated list of AnnualizedReturn for all stocks.
  // Annualized returns should be calculated in two steps:
  // 1. Calculate totalReturn = (sell_value - buy_value) / buy_value.
  // 1.1 Store the same as totalReturns
  // 2. Calculate extrapolated annualized returns by scaling the same in years span.
  // The formula is:
  // annualized_returns = (1 + total_returns) ^ (1 / total_num_years) - 1
  // 2.1 Store the same as annualized_returns
  // Test the same using below specified command. The build should be successful.
  // ./gradlew test --tests PortfolioManagerApplicationTest.testCalculateAnnualizedReturn

  // public static AnnualizedReturn calculateAnnualizedReturns(LocalDate endDate, PortfolioTrade trade,
  //     Double buyPrice, Double sellPrice) {
  //   double totalReturn = (sellPrice - buyPrice) / buyPrice;
  //   double numberOfYears = Period.between(trade.getPurchaseDate(), endDate).getYears();
  //   double annualized_returns = Math.pow(1 + totalReturn, 1.0 / numberOfYears) - 1;
  //   AnnualizedReturn anreturn =
  //       new AnnualizedReturn(trade.getSymbol(), annualized_returns, totalReturn);
  //   return anreturn;
  // }
  public static AnnualizedReturn calculateAnnualizedReturns(
        LocalDate endDate, PortfolioTrade trade, Double buyPrice, Double sellPrice) {

    double totalReturn = (sellPrice - buyPrice) / buyPrice;

    double totalYears = ChronoUnit.DAYS.between(trade.getPurchaseDate(), endDate) / 365.24;

    double annualizedReturn = Math.pow(1 + totalReturn, 1.0 / totalYears) - 1;

    return new AnnualizedReturn(trade.getSymbol(), annualizedReturn, totalReturn);
}






  // TODO: CRIO_TASK_MODULE_REFACTOR
  //  Once you are done with the implementation inside PortfolioManagerImpl and
  //  PortfolioManagerFactory, create PortfolioManager using PortfolioManagerFactory.
  //  Refer to the code from previous modules to get the List<PortfolioTrades> and endDate, and
  //  call the newly implemented method in PortfolioManager to calculate the annualized returns.

  // Note:
  // Remember to confirm that you are getting same results for annualized returns as in Module 3.

  public static List<AnnualizedReturn> mainCalculateReturnsAfterRefactor(String[] args) throws Exception {
    String file = args[0];
    LocalDate endDate = LocalDate.parse(args[1]);
    ObjectMapper objectMapper = getObjectMapper();
    PortfolioTrade[] portfolioTrades = objectMapper.readValue(resolveFileFromResources(args[0]), PortfolioTrade[].class);

    return portfolioManager.calculateAnnualizedReturn(Arrays.asList(portfolioTrades), endDate);
}



  public static void main(String[] args) throws Exception {
    Thread.setDefaultUncaughtExceptionHandler(new UncaughtExceptionHandler());
    ThreadContext.put("runId", UUID.randomUUID().toString());
    printJsonObject(mainCalculateReturnsAfterRefactor(args));



}

  }

