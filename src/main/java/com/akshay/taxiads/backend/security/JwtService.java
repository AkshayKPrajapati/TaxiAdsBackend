package com.akshay.taxiads.backend.security;

import com.akshay.taxiads.backend.model.Admin;
import com.akshay.taxiads.backend.model.Advertiser;
import com.akshay.taxiads.backend.model.Driver;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey key;
    private final long expirationMs;

    public JwtService(@Value("${jwt.secret}") String secret,
                      @Value("${jwt.expiration-ms}") long expirationMs) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMs = expirationMs;
    }

    public String generateToken(Driver driver) {
        Date now = new Date();
        return Jwts.builder()
                .subject(String.valueOf(driver.getId()))
                .claim("type", "DRIVER")
                .claim("driverCode", driver.getDriverCode())
                .claim("role", driver.getRole().name())
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expirationMs))
                .signWith(key)
                .compact();
    }

    public String generateToken(Admin admin) {
        Date now = new Date();
        return Jwts.builder()
                .subject(String.valueOf(admin.getId()))
                .claim("type", "ADMIN")
                .claim("adminCode", admin.getAdminCode())
                .claim("role", admin.getRole().name())
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expirationMs))
                .signWith(key)
                .compact();
    }
    
    public String generateToken(Advertiser advertiser) {
    	Date now = new Date();
        return Jwts.builder()
                .subject(String.valueOf(advertiser.getId()))
                .claim("type", "ADVERTISER")
                .claim("advertiserCode", advertiser.getAdvertiserCode())
                .claim("role", advertiser.getRole().name())
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expirationMs))
                .signWith(key)
                .compact();
    }
    public Claims parse(String token) {
        return Jwts.parser().verifyWith(key).build()
                .parseSignedClaims(token).getPayload();
    }

    public long getExpirationSeconds() {
        return expirationMs / 1000;
    }
}