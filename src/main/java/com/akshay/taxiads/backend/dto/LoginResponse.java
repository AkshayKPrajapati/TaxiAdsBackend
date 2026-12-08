package com.akshay.taxiads.backend.dto;

public class LoginResponse {

    private final String token;
    private final String tokenType = "Bearer";
    private final long expiresIn;      // seconds
    private final DriverResponse driver;

    public LoginResponse(String token, long expiresIn, DriverResponse driver) {
        this.token = token;
        this.expiresIn = expiresIn;
        this.driver = driver;
    }

    public String getToken() { return token; }
    public String getTokenType() { return tokenType; }
    public long getExpiresIn() { return expiresIn; }
    public DriverResponse getDriver() { return driver; }
}
