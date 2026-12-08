package com.akshay.taxiads.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.akshay.taxiads.backend.dto.AdvertiserLoginRequest;
import com.akshay.taxiads.backend.dto.AdvertiserLoginResponse;
import com.akshay.taxiads.backend.dto.AdvertiserRegisterRequest;
import com.akshay.taxiads.backend.dto.AdvertiserResponse;
import com.akshay.taxiads.backend.model.Status;
import com.akshay.taxiads.backend.service.AdvertiserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/advertisers")
public class AdvertiserController {

    private final AdvertiserService advertiserService;

    public AdvertiserController(AdvertiserService advertiserService) {
        this.advertiserService = advertiserService;
    }

    @PostMapping("/register")
    public ResponseEntity<AdvertiserResponse> register(@Valid @RequestBody AdvertiserRegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(advertiserService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AdvertiserLoginResponse> login(@Valid @RequestBody AdvertiserLoginRequest request) {
        return ResponseEntity.ok(advertiserService.login(request));
    }

    @GetMapping
    public List<AdvertiserResponse> getAll() {
        return advertiserService.getAll();
    }

    @GetMapping("/{id}")
    public AdvertiserResponse getById(@PathVariable Long id) {
        return advertiserService.getById(id);
    }

    @GetMapping("/code/{advertiserCode}")
    public AdvertiserResponse getByCode(@PathVariable String advertiserCode) {
        return advertiserService.getByAdvertiserCode(advertiserCode);
    }

    @PatchMapping("/{id}/status")
    public AdvertiserResponse updateStatus(@PathVariable Long id, @RequestParam Status status) {
        return advertiserService.updateStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        advertiserService.delete(id);
        return ResponseEntity.noContent().build();
    }
}