package com.crio.warmup.stock;

import com.crio.warmup.stock.dto.PortfolioTrade;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class TradeReader {

    private static ObjectMapper getObjectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        return objectMapper;
    }

    private static File resolveFileFromResources(String filename) throws URISyntaxException {
        return Paths.get(Thread.currentThread()
                .getContextClassLoader()
                .getResource(filename)
                .toURI())
                .toFile();
    }

    public static List<PortfolioTrade> readTradesFromJson(String filename) throws IOException, URISyntaxException {
        PortfolioTrade[] trades = getObjectMapper().readValue(resolveFileFromResources(filename), PortfolioTrade[].class);
        return Arrays.asList(trades);
    }
}
