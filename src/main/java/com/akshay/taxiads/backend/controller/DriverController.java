package com.akshay.taxiads.backend.controller;
import com.akshay.taxiads.backend.dto.DriverLoginRequest;
import com.akshay.taxiads.backend.dto.DriverRegisterRequest;
import com.akshay.taxiads.backend.dto.DriverResponse;
import com.akshay.taxiads.backend.dto.LoginResponse;
import com.akshay.taxiads.backend.dto.StatusRequest;
import com.akshay.taxiads.backend.service.DriverService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping("/register")
    public ResponseEntity<DriverResponse> register(@Valid @RequestBody DriverRegisterRequest request) {
        DriverResponse created = driverService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<DriverResponse> getAll() {
        return driverService.getAll();
    }

    @GetMapping("/{id}")
    public DriverResponse getById(@PathVariable Long id) {
        return driverService.getById(id);
    }

    @GetMapping("/code/{driverCode}")
    public DriverResponse getByDriverCode(@PathVariable String driverCode) {
        return driverService.getByDriverCode(driverCode);
    }

    @PatchMapping("/{id}/status")
    public DriverResponse updateStatus(@PathVariable Long id,
                                       @Valid @RequestBody StatusRequest request) {
        return driverService.updateStatus(id, request.getStatus());
    }
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody DriverLoginRequest request) {
        return driverService.login(request);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        driverService.delete(id);
        return ResponseEntity.noContent().build();   // 204
    }
}