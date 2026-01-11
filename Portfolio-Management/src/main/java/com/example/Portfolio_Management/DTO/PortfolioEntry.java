package com.example.Portfolio_Management.DTO;

public class PortfolioEntry {

    private String stockName;
    private int quantity;
    private Double currentPrice;
    private Double value;
    private Double profitLoss;

    public PortfolioEntry(){}

    public PortfolioEntry(String stockName, int quantity, Double currentPrice, Double value,Double profitLoss) {
        this.stockName = stockName;
        this.quantity = quantity;
        this.currentPrice = currentPrice;
        this.value = value;
        this.profitLoss=profitLoss;
    }

    public String getStockName() {
        return stockName;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Double getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(Double currentPrice) {
        this.currentPrice = currentPrice;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    public Double getProfitLoss() {
        return profitLoss;
    }

    public void setProfitLoss(Double profitLoss) {
        this.profitLoss = profitLoss;
    }
}
