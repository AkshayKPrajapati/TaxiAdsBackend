package com.akshay.taxiads.backend.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.akshay.taxiads.backend.dto.AdvertiserLoginRequest;
import com.akshay.taxiads.backend.dto.AdvertiserLoginResponse;
import com.akshay.taxiads.backend.dto.AdvertiserRegisterRequest;
import com.akshay.taxiads.backend.dto.AdvertiserResponse;
import com.akshay.taxiads.backend.model.Advertiser;
import com.akshay.taxiads.backend.model.Status;
import com.akshay.taxiads.backend.repository.AdvertiserRepository;
import com.akshay.taxiads.backend.security.JwtService;

@Service
public class AdvertiserService {

    private final AdvertiserRepository advertiserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AdvertiserService(AdvertiserRepository advertiserRepository,
                             PasswordEncoder passwordEncoder,
                             JwtService jwtService) {
        this.advertiserRepository = advertiserRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AdvertiserResponse register(AdvertiserRegisterRequest req) {
        String email = req.getEmail().trim().toLowerCase();
        String phone = req.getPhone().trim();

        if (advertiserRepository.existsByEmail(email))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
        if (advertiserRepository.existsByPhone(phone))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone already in use");

        Advertiser advertiser = new Advertiser();
        advertiser.setName(req.getName());
        advertiser.setCompanyName(req.getCompanyName());
        advertiser.setEmail(email);
        advertiser.setPhone(phone);
        advertiser.setPassword(passwordEncoder.encode(req.getPassword()));

        Advertiser saved = advertiserRepository.save(advertiser);
        saved.setAdvertiserCode(String.format("ADV%02d", saved.getId()));
        return AdvertiserResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public AdvertiserLoginResponse login(AdvertiserLoginRequest req) {
        String id = req.getIdentifier().trim();

        Advertiser advertiser = (id.contains("@")
                ? advertiserRepository.findByEmail(id.toLowerCase())
                : advertiserRepository.findByPhone(id))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));

        if (!passwordEncoder.matches(req.getPassword(), advertiser.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }

        if (advertiser.getStatus() != Status.ACTIVE) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Account is " + advertiser.getStatus());
        }

        String token = jwtService.generateToken(advertiser);
        return new AdvertiserLoginResponse(token, jwtService.getExpirationSeconds(),
                AdvertiserResponse.from(advertiser));
    }

    @Transactional(readOnly = true)
    public List<AdvertiserResponse> getAll() {
        return advertiserRepository.findAll().stream().map(AdvertiserResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public AdvertiserResponse getById(Long id) {
        return AdvertiserResponse.from(findEntity(id));
    }

    @Transactional(readOnly = true)
    public AdvertiserResponse getByAdvertiserCode(String advertiserCode) {
        return advertiserRepository.findByAdvertiserCode(advertiserCode)
                .map(AdvertiserResponse::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Advertiser not found"));
    }

    @Transactional
    public AdvertiserResponse updateStatus(Long id, Status status) {
        Advertiser advertiser = findEntity(id);
        advertiser.setStatus(status);
        return AdvertiserResponse.from(advertiser);
    }

    @Transactional
    public void delete(Long id) {
        advertiserRepository.delete(findEntity(id));
    }

    private Advertiser findEntity(Long id) {
        return advertiserRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Advertiser not found"));
    }
}