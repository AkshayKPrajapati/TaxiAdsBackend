package com.akshay.taxiads.backend.dto;

import com.akshay.taxiads.backend.model.Driver;

import java.time.LocalDateTime;

public class DriverResponse {

    //private Long id;
    private String driverCode;
    private String name;
    private String email;
    private String phone;
    private String vehicleNumber;
    private String role;
    private String status;
    private LocalDateTime createdDate;

    public static DriverResponse from(Driver d) {
        DriverResponse r = new DriverResponse();
       // r.id = d.getId();
        r.driverCode = d.getDriverCode();
        r.name = d.getName();
        r.email = d.getEmail();
        r.phone = d.getPhone();
        r.vehicleNumber = d.getVehicleNumber();
        r.role = d.getRole().name();
        r.status = d.getStatus().name();
        r.createdDate = d.getCreatedDate();
        return r;
    }

   // public Long getId() { return id; }
    public String getDriverCode() { return driverCode; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getVehicleNumber() { return vehicleNumber; }
    public String getRole() { return role; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedDate() { return createdDate; }
}
