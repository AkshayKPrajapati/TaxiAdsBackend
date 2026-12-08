package com.akshay.taxiads.backend.dto;
import com.akshay.taxiads.backend.model.Status;

import jakarta.validation.constraints.NotNull;

public class StatusRequest {
	 @NotNull(message = "Status is required")
	    private Status status;

	    public Status getStatus() { return status; }
	    public void setStatus(Status status) { this.status = status; }
}
