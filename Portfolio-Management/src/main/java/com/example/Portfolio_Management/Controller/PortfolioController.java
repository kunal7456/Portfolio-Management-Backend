package com.example.Portfolio_Management.Controller;

import com.example.Portfolio_Management.DTO.PortfolioDTO;
import com.example.Portfolio_Management.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/portfolio")
public class PortfolioController {

    @Autowired
    private UserService userService;

    @GetMapping("/user/{userId}")
    public PortfolioDTO getUserPortfolio(@PathVariable int userId){
        return userService.getUserPortfolio(userId);
    }

}
