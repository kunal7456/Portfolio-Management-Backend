package com.example.Portfolio_Management.Repository;

import com.example.Portfolio_Management.Entity.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository extends JpaRepository<Stock,Integer> {

}
