package com.examly.springapp.dto;

public class LoginDTO {

    private String token;
    private String username;
    private String password;
    private long userId;
    private String role;

    public LoginDTO() {
    }

    public LoginDTO(String token, String username, String password, long userId, String role) {
        this.token = token;
        this.username = username;
        this.password = password;
        this.userId = userId;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }

}