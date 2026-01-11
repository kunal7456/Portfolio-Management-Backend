package com.example.Portfolio_Management.Repository;

import com.example.Portfolio_Management.Entity.Trade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TradeRepository extends JpaRepository<Trade,Integer> {

    List<Trade>findByUserUserID(int userID);

}
