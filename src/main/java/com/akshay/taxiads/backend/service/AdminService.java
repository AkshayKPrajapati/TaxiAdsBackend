package com.akshay.taxiads.backend.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.akshay.taxiads.backend.dto.AdminCreateRequest;
import com.akshay.taxiads.backend.dto.AdminResponse;
import com.akshay.taxiads.backend.dto.LoginResponse;
import com.akshay.taxiads.backend.model.Admin;
import com.akshay.taxiads.backend.model.Status;
import com.akshay.taxiads.backend.repository.AdminRepository;

@Service
public class AdminService {

	private final AdminRepository adminRepository;
	private final PasswordEncoder passwordEncoder;

	public AdminService(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
		this.adminRepository = adminRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Transactional
	public AdminResponse register(AdminCreateRequest req) {
		if (adminRepository.existsByEmail(req.getEmail()))
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
		if (adminRepository.existsByPhone(req.getPhone()))
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone already in use");

		Admin admin = new Admin();
		admin.setName(req.getName());
		admin.setEmail(req.getEmail());
		admin.setPhone(req.getPhone());
		admin.setPassword(passwordEncoder.encode(req.getPassword()));

		Admin saved = adminRepository.save(admin);
		saved.setAdminCode(String.format("ADM%04d", saved.getId()));
		return AdminResponse.from(saved);
	}

	@Transactional(readOnly = true)
	public List<AdminResponse> getAll() {
		return adminRepository.findAll().stream().map(AdminResponse::from).toList();
	}

	@Transactional(readOnly = true)
	public AdminResponse getById(Long id) {
		return AdminResponse.from(findEntity(id));
	}

	@Transactional(readOnly = true)
	public AdminResponse getByAdminCode(String adminCode) {
		return adminRepository.findByAdminCode(adminCode).map(AdminResponse::from)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Admin not found"));
	}

	@Transactional
	public AdminResponse updateStatus(Long id, Status status) {
		Admin admin = findEntity(id);
		admin.setStatus(status);
		return AdminResponse.from(admin);
	}

	@Transactional
	public void delete(Long id) {
		adminRepository.delete(findEntity(id));
	}

	/*
	 * public LoginResponse login(AdminLoginRequest req) { Admin admin =
	 * adminRepository.findByEmail(req.getEmail()) .orElseThrow(() -> new
	 * ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));
	 * 
	 * if (!passwordEncoder.matches(req.getPassword(), admin.getPassword())) throw
	 * new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
	 * 
	 * if (admin.getStatus() != Status.ACTIVE) throw new
	 * ResponseStatusException(HttpStatus.FORBIDDEN, "Account is not active");
	 * 
	 * // Build LoginResponse the same way DriverService.login does return new
	 * LoginResponse(...) null; }
	 */

	private Admin findEntity(Long id) {
		return adminRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Admin not found"));
	}
}