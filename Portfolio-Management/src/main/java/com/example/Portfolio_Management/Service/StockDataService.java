package com.example.Portfolio_Management.Service;

import com.example.Portfolio_Management.DTO.HistoricalPrice;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class StockDataService {

    @Value("${alpha.vantage.api.key}")
    private String apiKey;

    @Value("${alpha.vantage.base.url}")
    private String baseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    @Cacheable(value = "stockPrices", key = "#symbol", unless = "#result == null")
    public Double getRealTimePrice(String symbol) {
        String url = String.format("%s?function=GLOBAL_QUOTE&symbol=%s&apikey=%s", baseUrl, symbol, apiKey);
        try {
            ResponseEntity<JsonNode> response = restTemplate.getForEntity(url, JsonNode.class);
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                JsonNode root = response.getBody();
                JsonNode quote = root.get("Global Quote");
                if (quote != null && quote.has("05. price")) {
                    String priceStr = quote.get("05. price").asText();
                    return Double.valueOf(priceStr);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<HistoricalPrice> getHistoricalData(String symbol) {
        String url = String.format("%s?function=TIME_SERIES_DAILY&symbol=%s&apikey=%s", baseUrl, symbol, apiKey);
        List<HistoricalPrice> historicalPrices = new ArrayList<>();
        try {
            ResponseEntity<JsonNode> response = restTemplate.getForEntity(url, JsonNode.class);
            if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
                JsonNode root = response.getBody();
                JsonNode timeSeries = root.get("Time Series (Daily)");
                if (timeSeries != null) {
                    Iterator<String> dates = timeSeries.fieldNames();
                    while (dates.hasNext()) {
                        String dateStr = dates.next();
                        JsonNode dayData = timeSeries.get(dateStr);
                        HistoricalPrice hp = new HistoricalPrice();
                        hp.setDate(LocalDate.parse(dateStr));
                        hp.setOpen(dayData.get("1. open").asDouble());
                        hp.setHigh(dayData.get("2. high").asDouble());
                        hp.setLow(dayData.get("3. low").asDouble());
                        hp.setClose(dayData.get("4. close").asDouble());
                        hp.setVolume(dayData.get("5. volume").asLong());
                        historicalPrices.add(hp);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return historicalPrices;
    }
}
