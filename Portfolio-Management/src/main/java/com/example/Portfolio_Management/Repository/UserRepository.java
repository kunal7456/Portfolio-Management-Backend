package com.example.Portfolio_Management.Repository;

import com.example.Portfolio_Management.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User,Integer> {

    @Query("Select sum(t.quantity) from from Trade t where t.user.userID= :userID and t.stock.stockID= :stockID")
    Integer findUserPortfolioStockQuantity(@Param("userID")int userID,@Param("stockID")int stockID);

    User findByUserName(String userName);

}
