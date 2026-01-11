package com.example.Portfolio_Management.Security;

public class JWTRequest {

    private String userName;
    private String password;

    public JWTRequest(){}

    public JWTRequest(String username, String password) {
        this.userName = username;
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String username) {
        this.userName = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
