package com.example.Portfolio_Management.Controller;

import com.example.Portfolio_Management.DTO.PortfolioDTO;
import com.example.Portfolio_Management.Entity.User;
import com.example.Portfolio_Management.Repository.UserRepository;
import com.example.Portfolio_Management.Service.CustomerUserDetailsService;
import com.example.Portfolio_Management.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private CustomerUserDetailsService customerUserDetailsService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String registerUser(@RequestBody User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        customerUserDetailsService.registerUser(user);
        return "User registered successfully!";
    }
    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id){
        Optional<User>user=userService.getUserByID(id);
        return user.map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public String deleteUserById(@PathVariable int id){
        userService.deleteByID(id);
        return "succesfully deleted";
    }

    @GetMapping("/portfolio")
    public ResponseEntity<PortfolioDTO> getUserPortfolio(@RequestParam int userId) {
        PortfolioDTO portfolio = userService.getUserPortfolio(userId);
        return ResponseEntity.ok(portfolio);
    }

}
