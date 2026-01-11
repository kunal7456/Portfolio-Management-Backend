package com.example.Portfolio_Management.Repository;

import com.example.Portfolio_Management.Entity.Holding;
import com.example.Portfolio_Management.Entity.Stock;
import com.example.Portfolio_Management.Entity.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface HoldingRepository extends JpaRepository<Holding,Long> {

    Optional<Holding> findByUserAndStock(User user, Stock stock);

    List<Holding> findByUserUserID(int userID);

    @Transactional
    @Modifying
    @Query("Delete from Holding h where h.user.id=:userId and h.stock.id=:stockId")
    void deleteByUserIdAndStockId(int userId,int stockId);

}
