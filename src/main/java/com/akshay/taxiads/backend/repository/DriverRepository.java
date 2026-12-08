package com.akshay.taxiads.backend.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.akshay.taxiads.backend.model.Driver;

public interface DriverRepository extends JpaRepository<Driver, Long>{
	Optional<Driver> findByEmail(String email);
    Optional<Driver> findByPhone(String phone);
    Optional<Driver> findByDriverCode(String driverCode);
    Optional<Driver> findByVehicleNumber(String vehicleNumber);

    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
    boolean existsByVehicleNumber(String vehicleNumber);
}