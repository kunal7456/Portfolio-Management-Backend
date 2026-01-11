package com.example.Portfolio_Management.DTO;


public class StockDTO {

    private int stockID;
    private String stockName;
    private String symbol;

    public StockDTO(){}


    public StockDTO(int stockID, String stockName,String symbol) {
        this.stockID = stockID;
        this.stockName = stockName;
        this.symbol = symbol;
    }

    public int getStockID() {
        return stockID;
    }

    public void setStockID(int stockID) {
        this.stockID = stockID;
    }

    public String getStockName() {
        return stockName;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
}
