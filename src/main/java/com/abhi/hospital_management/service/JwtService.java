package com.abhi.hospital_management.service;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

import com.abhi.hospital_management.entity.User;

@Service
public class JwtService {
	
	@Value("${jwt.secret}")
	private String secret;
	
	@Value("${jwt.expiration-ms}")
	private long expirationMs;
	
	private SecretKey key;
	
	// Initialize secret key
	@PostConstruct
	public void init() {
		byte[] keyBytes = Decoders.BASE64.decode(secret);
		key = Keys.hmacShaKeyFor(keyBytes);
	}
    
	 // Generate JWT token
		public String generateToken(String username) {
		
		    return Jwts.builder()
		            .subject(username)
		            .issuedAt(new Date())
		            .expiration(new Date(System.currentTimeMillis() + expirationMs))
		            .signWith(key)
		            .compact();
		}

    
	 // Extract username from token
	    public String extractUsername(String token) {
	
	        return extractAllClaims(token).getSubject();
	    }
	    
	    
	 // Extract expiration date
	    public Date extractExpiration(String token) {
	
	        return extractAllClaims(token).getExpiration();
	    }
    
	 // Validate token
	    public boolean isTokenValid(String token, UserDetails userDetails) {
	        try {
	            return extractUsername(token).equals(userDetails.getUsername())
	                    && extractExpiration(token).after(new Date());
	        } catch (JwtException | IllegalArgumentException ex) {
	            return false;
	        }
	    }
	    
	    // Extract all claims from token
	    private Claims extractAllClaims(String token) {

	        return Jwts.parser()
	                .verifyWith(key)
	                .build()
	                .parseSignedClaims(token)
	                .getPayload();
	    }
	}