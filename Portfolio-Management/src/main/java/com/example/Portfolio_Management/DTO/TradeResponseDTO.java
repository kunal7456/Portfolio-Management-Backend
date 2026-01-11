package com.example.Portfolio_Management.DTO;

public class TradeResponseDTO {

    private String status;
    private String message;

    public TradeResponseDTO(){}

    public TradeResponseDTO(String status, String message) {
        this.status = status;
        this.message = message;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
