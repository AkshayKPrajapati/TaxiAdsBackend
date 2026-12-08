package com.akshay.taxiads.backend.dto;

import jakarta.validation.constraints.NotBlank;

public class AdvertiserLoginRequest {

    @NotBlank
    private String identifier; // email or phone

    @NotBlank
    private String password;

    public String getIdentifier() { return identifier; }
    public void setIdentifier(String identifier) { this.identifier = identifier; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}