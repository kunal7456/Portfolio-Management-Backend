package com.example.Portfolio_Management.Service;

import com.example.Portfolio_Management.DTO.TradeRequestDTO;
import com.example.Portfolio_Management.DTO.TradeResponseDTO;
import com.example.Portfolio_Management.Entity.Holding;
import com.example.Portfolio_Management.Entity.Stock;
import com.example.Portfolio_Management.Entity.Trade;
import com.example.Portfolio_Management.Entity.User;
import com.example.Portfolio_Management.Repository.HoldingRepository;
import com.example.Portfolio_Management.Repository.StockRepository;
import com.example.Portfolio_Management.Repository.TradeRepository;
import com.example.Portfolio_Management.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TradeService {

    @Autowired
    private TradeRepository tradeRepository;

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HoldingRepository holdingRepository;

    @CacheEvict(value = "portfolioCache", key = "#tradeRequestDTO.userID")
    public TradeResponseDTO processTrade(TradeRequestDTO tradeRequestDTO){

        Optional<User>userOpt=userRepository.findById(tradeRequestDTO.getUserID());
        if(userOpt.isEmpty()){
            return new TradeResponseDTO("Failure","Invalid User Account Id");
        }
        Optional<Stock>stockOpt=stockRepository.findById(tradeRequestDTO.getStockID());

        int userID=tradeRequestDTO.getUserID();
        int stockID=tradeRequestDTO.getStockID();

        if(stockOpt.isEmpty()){
            return new TradeResponseDTO("Failure","Invalid Stock ID");
        }

        if(!"Buy".equalsIgnoreCase(tradeRequestDTO.getTradeType()) && !"Sell".equalsIgnoreCase(tradeRequestDTO.getTradeType())){
            return new TradeResponseDTO("Failure","Invalid Trade Type");
        }

        if(tradeRequestDTO.getQuantity() <= 0){
            return new TradeResponseDTO("Failure", "Quantity must be positive");
        }

        if("Sell".equalsIgnoreCase(tradeRequestDTO.getTradeType())){
            User user = userOpt.get();
            Stock stock = stockOpt.get();
            Optional<Holding> holdingOpt = holdingRepository.findByUserAndStock(user, stock);
            int ownedQuantity = holdingOpt.map(Holding::getQuantity).orElse(0);
            if(tradeRequestDTO.getQuantity() > ownedQuantity){
                return new TradeResponseDTO("Failure", "You don't have that much quantity to sell");
            }
        }

        String result = executeTrade(tradeRequestDTO);
        if(result.equals("Success")){
            return new TradeResponseDTO("Success", "Process Completed");
        }
        return new TradeResponseDTO("Failure", "Trade processing failed");


    }

    public List<Trade> getTradesByUserID(int userID){
        return tradeRepository.findByUserUserID(userID);
    }

    @Transactional
    private String executeTrade(TradeRequestDTO tradeRequestDTO){
        Trade trade=convertToEntity(tradeRequestDTO);
        tradeRepository.save(trade);
        updateHolding(trade);
        return "Success";
    }

    private void updateHolding(Trade trade) {
        User user=trade.getUser();
        Stock stock=trade.getStock();
        int tradeQuantity=trade.getQuantity();
        Optional<Holding>holdingOpt=holdingRepository.findByUserAndStock(user,stock);
        if(holdingOpt.isPresent()){
            Holding holding=holdingOpt.get();
            if("Buy".equalsIgnoreCase(trade.getTradeType())){

                double tot=(holding.getQuantity()*holding.getAverageCost())+(tradeQuantity*trade.getPrice());
                int newQnty=holding.getQuantity()+tradeQuantity;
                double newAvgCost=tot/newQnty;
                holding.setQuantity(newQnty);
                holding.setAverageCost(newAvgCost);

            } else if ("Sell".equalsIgnoreCase(trade.getTradeType())) {
                int newQnty=holding.getQuantity()-tradeQuantity;
                if(newQnty==0){
                    holdingRepository.delete(holding);
                }


            }
            holdingRepository.save(holding);
        }
        else{
            if("Buy".equalsIgnoreCase(trade.getTradeType())){
                Holding holding = new Holding(user, stock, tradeQuantity);
                holding.setAverageCost(trade.getPrice());
                holdingRepository.save(holding);
            }
        }
    }


    private Trade convertToEntity(TradeRequestDTO tradeRequestDTO) {
        User user = userRepository.findById(tradeRequestDTO.getUserID())
                .orElseThrow(() -> new IllegalArgumentException("Invalid user ID: " + tradeRequestDTO.getUserID()));
        Stock stock = stockRepository.findById(tradeRequestDTO.getStockID())
                .orElseThrow(() -> new IllegalArgumentException("Invalid stock ID: " + tradeRequestDTO.getStockID()));
        Trade trade = new Trade();
        trade.setUser(user);
        trade.setStock(stock);
        trade.setQuantity(tradeRequestDTO.getQuantity());
        // For demonstration, using stock's closePrice as the trade price.
        trade.setPrice(tradeRequestDTO.getTradePrice());
        trade.setTradeType(tradeRequestDTO.getTradeType());
        trade.setTimestamp(LocalDate.now());
        return trade;
    }


}
