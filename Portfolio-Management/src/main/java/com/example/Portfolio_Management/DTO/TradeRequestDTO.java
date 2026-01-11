package com.example.Portfolio_Management.DTO;

public class TradeRequestDTO {

    private int userID;
    private int stockID;
    private String tradeType;
    private int quantity;
    private double tradePrice;

    public TradeRequestDTO(){}

    public TradeRequestDTO(int userID, int stockID, String tradeType, int quantity,double tradePrice) {
        this.userID = userID;
        this.stockID = stockID;
        this.tradeType = tradeType;
        this.quantity = quantity;
        this.tradePrice=tradePrice;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public int getStockID() {
        return stockID;
    }

    public void setStockID(int stockID) {
        this.stockID = stockID;
    }

    public String getTradeType() {
        return tradeType;
    }

    public void setTradeType(String tradeType) {
        this.tradeType = tradeType;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTradePrice() {
        return tradePrice;
    }

    public void setTradePrice(double tradePrice) {
        this.tradePrice = tradePrice;
    }
}
