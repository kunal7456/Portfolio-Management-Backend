package com.example.Portfolio_Management.Service;

import com.example.Portfolio_Management.DTO.StockDTO;
import com.example.Portfolio_Management.Entity.Stock;
import com.example.Portfolio_Management.Repository.StockRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;

@Service
public class StockService {

    @Autowired
    private StockRepository stockRepository;

    @Cacheable(value = "stocksCache")
    public List<StockDTO>getAllStocks(){
        return stockRepository.findAll().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @Cacheable(value = "stocksCache", key = "#stockID")
    public Optional<StockDTO> getStock(int stockID){
        return stockRepository.findById(stockID).map(this::convertToDTO);
    }

    public StockDTO saveStock(StockDTO stockDTO){
        Stock stock=convertToEntity(stockDTO);
        return convertToDTO(stockRepository.save(stock));
    }

    public void deleteStock(int stockID){
        stockRepository.deleteById(stockID);
    }

    public Optional<StockDTO> updateStock(int stockID, StockDTO stockDTO) {
        Optional<Stock> existingStock = stockRepository.findById(stockID);
        if(existingStock.isPresent()){
            Stock stock = existingStock.get();
            Stock updatedStock = stockRepository.save(stock);
            return Optional.of(convertToDTO(updatedStock));
        }
        return Optional.empty();
    }


    private StockDTO convertToDTO(Stock stock){
        return new StockDTO(
                stock.getStockID(),
                stock.getStockName(),
                stock.getSymbol()
        );
    }

    private Stock convertToEntity(StockDTO stockDTO){
        Stock stock = new Stock();
        stock.setStockID(stockDTO.getStockID());
        stock.setStockName(stockDTO.getStockName());
        stock.setSymbol(stockDTO.getSymbol());
        return stock;
    }

}
