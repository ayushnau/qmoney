package com.crio.warmup.stock;

import com.crio.warmup.stock.dto.AnnualizedReturn;
import com.crio.warmup.stock.dto.PortfolioTrade;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class AnnualizedReturnCalculator {

    public static AnnualizedReturn calculateAnnualizedReturns(LocalDate endDate,
                                                              PortfolioTrade trade,
                                                              Double buyPrice,
                                                              Double sellPrice) {
        double totalReturn = (sellPrice - buyPrice) / buyPrice;
        double totalYears = ChronoUnit.DAYS.between(trade.getPurchaseDate(), endDate) / 365.24;
        double annualizedReturn = Math.pow(1 + totalReturn, 1.0 / totalYears) - 1;
        return new AnnualizedReturn(trade.getSymbol(), annualizedReturn, totalReturn);
    }
}
