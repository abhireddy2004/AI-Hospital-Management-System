package com.abhi.hospital_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterRequest {
	 @NotBlank(message = "Enter Username")
	 @Size(max = 255, message = "Username cannot exceed 255 characters")
    private String username;
	 
	@NotBlank(message = "Enter your password")
	@Size(min = 8,max = 72, message = "Password must contain 8 characters")
    private String password;
	
	public RegisterRequest() {
		
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	
}
