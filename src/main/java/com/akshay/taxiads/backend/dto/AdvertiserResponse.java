package com.akshay.taxiads.backend.dto;

import com.akshay.taxiads.backend.model.Advertiser;
import com.akshay.taxiads.backend.model.Status;

public class AdvertiserResponse {
	String advertiserCode;
	String name;
	String companyName;
	String email;
	String phone;
	String role;
	String status;

	public static AdvertiserResponse from(Advertiser advertiser) {
		AdvertiserResponse advertiserResponse = new AdvertiserResponse();
		advertiserResponse.advertiserCode = advertiser.getAdvertiserCode();
		advertiserResponse.name = advertiser.getName();
		advertiserResponse.companyName = advertiser.getCompanyName();
		advertiserResponse.email = advertiser.getEmail();
		advertiserResponse.phone = advertiser.getPhone();
		advertiserResponse.role = advertiser.getRole().name();
		advertiserResponse.status = advertiser.getStatus().name();
		return advertiserResponse;

	}

	public String getAdvertiserCode() {
		return advertiserCode;
	}

	public void setAdvertiserCode(String advertiserCode) {
		this.advertiserCode = advertiserCode;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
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

}
