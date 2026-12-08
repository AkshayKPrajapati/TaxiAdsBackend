package com.akshay.taxiads.backend.service;
import com.akshay.taxiads.backend.dto.DriverRegisterRequest;
import com.akshay.taxiads.backend.dto.DriverResponse;
import com.akshay.taxiads.backend.model.Driver;
import com.akshay.taxiads.backend.model.Status;
import com.akshay.taxiads.backend.repository.DriverRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class DriverService {

    private final DriverRepository driverRepository;
    private final PasswordEncoder passwordEncoder;

    public DriverService(DriverRepository driverRepository, PasswordEncoder passwordEncoder) {
        this.driverRepository = driverRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public DriverResponse register(DriverRegisterRequest req) {
        String email = req.getEmail().trim().toLowerCase();
        String vehicleNumber = req.getVehicleNumber().replaceAll("[\\s-]", "").toUpperCase();

        if (driverRepository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }
        if (driverRepository.existsByPhone(req.getPhone())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone already registered");
        }
        if (driverRepository.existsByVehicleNumber(vehicleNumber)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Vehicle number already registered");
        }

        Driver driver = new Driver();
        driver.setName(req.getName().trim());
        driver.setEmail(email);
        driver.setPhone(req.getPhone());
        driver.setPassword(passwordEncoder.encode(req.getPassword()));
        driver.setVehicleNumber(vehicleNumber);

        Driver saved = driverRepository.save(driver);              // id generated here
        saved.setDriverCode(String.format("Driver%02d", saved.getId()));
        return DriverResponse.from(saved);                         // code saved on commit
    }

    @Transactional(readOnly = true)
    public DriverResponse getById(Long id) {
        return DriverResponse.from(findOrThrow(id));
    }

    @Transactional(readOnly = true)
    public DriverResponse getByDriverCode(String code) {
        Driver driver = driverRepository.findByDriverCode(code)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Driver not found"));
        return DriverResponse.from(driver);
    }

    @Transactional(readOnly = true)
    public List<DriverResponse> getAll() {
        return driverRepository.findAll().stream().map(DriverResponse::from).toList();
    }

    @Transactional
    public DriverResponse updateStatus(Long id, Status status) {
        Driver driver = findOrThrow(id);
        driver.setStatus(status);
        return DriverResponse.from(driver);
    }

    private Driver findOrThrow(Long id) {
        return driverRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Driver not found"));
    }
}