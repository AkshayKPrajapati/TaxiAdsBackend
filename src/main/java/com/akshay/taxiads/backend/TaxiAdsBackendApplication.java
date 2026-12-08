package com.akshay.taxiads.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TaxiAdsBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaxiAdsBackendApplication.class, args);
		System.out.println("Application is runing on 8080");
	}

}
