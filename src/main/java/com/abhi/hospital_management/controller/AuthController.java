package com.abhi.hospital_management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.abhi.hospital_management.dto.RegisterRequest;
import com.abhi.hospital_management.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    
    public AuthController(AuthService authService) {
    	this.authService = authService;
    }
    
    //Register User
    @PostMapping("/register")
    public ResponseEntity<String> register(
    		@Valid @RequestBody RegisterRequest request){
    	authService.register(request);
    	
    	return ResponseEntity
    			.status(HttpStatus.CREATED)
    			.body("User registered successfully");
    }
    
    //Login user
    @PostMapping("/login")
    public ResponseEntity<String> login(
    		@RequestParam String username,
    		@RequestParam String password){
    	
    	String token = authService.login(username, password);
    	
    	return ResponseEntity.ok(token);
    }
}
