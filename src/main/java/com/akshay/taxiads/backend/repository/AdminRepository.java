package com.akshay.taxiads.backend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akshay.taxiads.backend.model.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long>{
	 Optional<Admin> findByEmail(String email);
	    Optional<Admin> findByPhone(String phone);
	    Optional<Admin> findByAdminCode(String adminCode);

	    boolean existsByEmail(String email);
	    boolean existsByPhone(String phone);
}
