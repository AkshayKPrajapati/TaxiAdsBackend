package com.akshay.taxiads.backend.dto;

public class AdvertiserLoginResponse {

    private final String token;
    private final long expiresInSeconds;
    private final AdvertiserResponse advertiser;
    private final String tokenType = "Bearer";
    public AdvertiserLoginResponse(String token, long expiresInSeconds, AdvertiserResponse advertiser) {
        this.token = token;
        this.expiresInSeconds = expiresInSeconds;
        this.advertiser = advertiser;
    }

    public String getToken() { return token; }
    public long getExpiresInSeconds() { return expiresInSeconds; }
    public AdvertiserResponse getAdvertiser() { return advertiser; }
	public String getTokenType() {return tokenType;}
    
}