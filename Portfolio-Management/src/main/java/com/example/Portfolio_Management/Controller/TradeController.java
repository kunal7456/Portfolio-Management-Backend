package com.example.Portfolio_Management.Controller;

import com.example.Portfolio_Management.DTO.TradeRequestDTO;
import com.example.Portfolio_Management.DTO.TradeResponseDTO;
import com.example.Portfolio_Management.Entity.Trade;
import com.example.Portfolio_Management.Service.TradeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trades")
public class TradeController {

    @Autowired
    private TradeService tradeService;

    @PostMapping
    public TradeResponseDTO executeTrade(@RequestBody TradeRequestDTO tradeRequestDTO){
        return tradeService.processTrade(tradeRequestDTO);
    }

    @GetMapping("/user/{userId}")
    public List<Trade> getTradesByUserId(@PathVariable int userId){
        return tradeService.getTradesByUserID(userId);
    }

}
