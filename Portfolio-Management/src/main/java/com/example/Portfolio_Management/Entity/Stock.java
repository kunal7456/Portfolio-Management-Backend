package com.example.Portfolio_Management.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="stocks")
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int stockID;

    @Column(name = "stockName",nullable = false)
    private String stockName;

    @Column(name="symbol",nullable = false, unique = true)
    private String symbol;

    public Stock(){}

    public Stock(String stockName, String symbol) {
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
