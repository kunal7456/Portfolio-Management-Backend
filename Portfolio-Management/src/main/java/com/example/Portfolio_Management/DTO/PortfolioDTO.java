package com.example.Portfolio_Management.DTO;

import java.util.List;

public class PortfolioDTO {

    private List<PortfolioEntry>entries;

    private double totalValue;

    public PortfolioDTO(){}

    public PortfolioDTO(List<PortfolioEntry> entries, double totalValue) {
        this.entries = entries;
        this.totalValue = totalValue;
    }

    public List<PortfolioEntry> getEntries() {
        return entries;
    }

    public void setEntries(List<PortfolioEntry> entries) {
        this.entries = entries;
    }

    public double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(double totalValue) {
        this.totalValue = totalValue;
    }
}
