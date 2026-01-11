package com.example.Portfolio_Management.Service;

import com.example.Portfolio_Management.DTO.PortfolioDTO;
import com.example.Portfolio_Management.DTO.PortfolioEntry;
import com.example.Portfolio_Management.Entity.Holding;
import com.example.Portfolio_Management.Entity.User;
import com.example.Portfolio_Management.Repository.HoldingRepository;
import com.example.Portfolio_Management.Repository.TradeRepository;
import com.example.Portfolio_Management.Repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private HoldingRepository holdingRepository;

    @Autowired
    private StockDataService stockDataService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TradeRepository tradeRepository;


    @Cacheable(value = "portfolioCache", key = "#userId")
    public PortfolioDTO getUserPortfolio(int userId){

        List<Holding>holdings=holdingRepository.findByUserUserID(userId);
        double totalPortfolioValue=0;
        List<PortfolioEntry>entries=new ArrayList<>();

        for(Holding holding:holdings){
            String stockName=holding.getStock().getStockName();
            String symbol=holding.getStock().getSymbol();
            int quantityHeld=holding.getQuantity();

            Double currentPrice= stockDataService.getRealTimePrice(symbol);
            double currentValue=(currentPrice!=null ? currentPrice:0)*quantityHeld;
            totalPortfolioValue+=currentValue;

            double averageCost=holding.getAverageCost();

            double profitLoss=(currentPrice!=null ? (currentPrice-averageCost):0)*quantityHeld;

            PortfolioEntry entry = new PortfolioEntry(stockName, quantityHeld, currentPrice, currentValue, profitLoss);
            entries.add(entry);

        }

        return new PortfolioDTO(entries,totalPortfolioValue);

    }

    public void deleteByID(int userId){
        userRepository.deleteById(userId);
    }

    public Optional<User> getUserByID(int userId){
        Optional<User>user=userRepository.findById(userId);
        return user;
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }




}
