package com.akshay.taxiads.backend.controller;

import com.akshay.taxiads.backend.dto.AdminCreateRequest;
import com.akshay.taxiads.backend.dto.AdminLoginRequest;
import com.akshay.taxiads.backend.dto.AdminLoginResponse;
import com.akshay.taxiads.backend.dto.AdminResponse;
import com.akshay.taxiads.backend.dto.LoginRequest;
import com.akshay.taxiads.backend.dto.LoginResponse;
import com.akshay.taxiads.backend.dto.StatusRequest;
import com.akshay.taxiads.backend.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping("/register")
    public ResponseEntity<AdminResponse> register(@Valid @RequestBody AdminCreateRequest request) {
        AdminResponse created = adminService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<AdminResponse> getAll() {
        return adminService.getAll();
    }

    @GetMapping("/{id}")
    public AdminResponse getById(@PathVariable Long id) {
        return adminService.getById(id);
    }

    @GetMapping("/code/{adminCode}")
    public AdminResponse getByAdminCode(@PathVariable String adminCode) {
        return adminService.getByAdminCode(adminCode);
    }

    @PatchMapping("/{id}/status")
    public AdminResponse updateStatus(@PathVariable Long id,
                                      @Valid @RequestBody StatusRequest request) {
        return adminService.updateStatus(id, request.getStatus());
    }

	
    @PostMapping("/login")
    public AdminLoginResponse login(@Valid @RequestBody AdminLoginRequest request) {
        return adminService.login(request);
    }
	 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        adminService.delete(id);
        return ResponseEntity.noContent().build();   // 204
    }
}