package com.example.Portfolio_Management.Controller;

import com.example.Portfolio_Management.Security.JWTRequest;
import com.example.Portfolio_Management.Security.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private JWTUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody JWTRequest authenticationRequest, HttpServletResponse response) {
        try {
            // Authenticate using the credentials provided in the request body
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authenticationRequest.getUserName(), authenticationRequest.getPassword())
            );
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Incorrect username or password");
        }

        // Load user details and generate a JWT token
        final UserDetails userDetails = userDetailsService.loadUserByUsername(authenticationRequest.getUserName());
        String token = jwtUtil.generateToken(userDetails);

        // Store the token in an HTTP-only cookie
        jwtUtil.addTokenToCookie(response, token);

        // Return a success response (the token is now stored in the cookie)
        return ResponseEntity.ok("Login Successful!");
    }   

    @PostMapping("/logout")
    public String logout(HttpServletResponse response) {
        Cookie cookie = new Cookie("jwtToken", null);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath("/");
        cookie.setMaxAge(0); // Expire the cookie immediately
        response.addCookie(cookie);

        return "Logged out successfully!";
    }


}
