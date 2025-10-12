package com.crio.warmup.stock;

import com.crio.warmup.stock.dto.Candle;
import com.crio.warmup.stock.dto.PortfolioTrade;
import com.crio.warmup.stock.dto.TiingoCandle;
import com.crio.warmup.stock.dto.TotalReturnsDto;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TiingoService {

    private static final String TOKEN = "0f5c3184eb3633454192c5015cd6a62766e250da";

    public static String prepareUrl(PortfolioTrade trade, LocalDate endDate, String token) {
        return "https://api.tiingo.com/tiingo/daily/" + trade.getSymbol() +
                "/prices?startDate=" + trade.getPurchaseDate() +
                "&endDate=" + endDate + "&token=" + token;
    }

    public static List<Candle> fetchCandles(PortfolioTrade trade, LocalDate endDate) {
        RestTemplate restTemplate = new RestTemplate();
        String url = prepareUrl(trade, endDate, TOKEN);
        TiingoCandle[] candles = restTemplate.getForObject(url, TiingoCandle[].class);
        return Arrays.asList(candles);
    }

    public static List<TotalReturnsDto> getTotalReturns(List<PortfolioTrade> trades, LocalDate endDate) {
        RestTemplate restTemplate = new RestTemplate();
        List<TotalReturnsDto> results = new ArrayList<>();

        for (PortfolioTrade trade : trades) {
            String url = prepareUrl(trade, endDate, TOKEN);
            TiingoCandle[] tiingoCandles = restTemplate.getForObject(url, TiingoCandle[].class);
            if (tiingoCandles != null && tiingoCandles.length > 0) {
                results.add(new TotalReturnsDto(trade.getSymbol(),
                        tiingoCandles[tiingoCandles.length - 1].getClose()));
            }
        }
        return results;
    }

    public static Double getClosingPriceOnEndDate(List<Candle> candles) {
        Candle latest = candles.get(0);
        for (Candle c : candles) {
            if (c.getDate().isAfter(latest.getDate())) {
                latest = c;
            }
        }
        return latest.getClose();
    }

    public static Double getOpeningPriceOnStartDate(List<Candle> candles) {
        Candle first = candles.get(0);
        for (Candle c : candles) {
            if (c.getDate().isBefore(first.getDate())) {
                first = c;
            }
        }
        return first.getOpen();
    }
}
