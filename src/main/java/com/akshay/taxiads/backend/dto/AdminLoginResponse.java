package com.akshay.taxiads.backend.dto;
public class AdminLoginResponse {

    private final String token;
    private final String tokenType = "Bearer";
    private final long expiresIn;      // seconds
    private final AdminResponse adminResponse;

    public AdminLoginResponse(String token, long expiresIn, AdminResponse adminResponse) {
        this.token = token;
        this.expiresIn = expiresIn;
        this.adminResponse = adminResponse;
    }

    public String getToken() { return token; }
    public String getTokenType() { return tokenType; }
    public long getExpiresIn() { return expiresIn; }
    public AdminResponse getAdminResponse() { return adminResponse; }
}
