package com.akshay.taxiads.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.akshay.taxiads.backend.model.Advertiser;
import com.akshay.taxiads.backend.model.Status;

@Repository
public interface AdvertiserRepository extends JpaRepository<Advertiser, Long> {

    Optional<Advertiser> findByEmail(String email);

    Optional<Advertiser> findByPhone(String phone);

    Optional<Advertiser> findByAdvertiserCode(String advertiserCode);

    boolean existsByEmail(String email);

    boolean existsByPhone(String phone);

    boolean existsByAdvertiserCode(String advertiserCode);

    List<Advertiser> findByStatus(Status status);
}