package com.akshay.taxiads.backend.dto;

import java.time.LocalDateTime;

import com.akshay.taxiads.backend.model.Admin;
import com.akshay.taxiads.backend.model.Advertiser;

public class AdminResponse {
	private String adminCode;
	private String name;
	private String email;
	private String phone;
	private String role;
	private String status;
	private LocalDateTime createdDate;

	public static AdminResponse from(Admin saved) {
		AdminResponse adminResponse = new AdminResponse();

		adminResponse.adminCode = saved.getAdminCode();
		adminResponse.name = saved.getName();
		adminResponse.email = saved.getEmail();
		adminResponse.phone = saved.getPhone();

		adminResponse.role = saved.getRole().name();
		adminResponse.status = saved.getStatus().name();
		adminResponse.createdDate = saved.getCreatedDate();
		return adminResponse;
	}

	public String getAdminCode() {
		return adminCode;
	}

	public void setAdminCode(String adminCode) {
		this.adminCode = adminCode;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}

}
