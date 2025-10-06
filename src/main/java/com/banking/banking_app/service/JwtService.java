package com.banking.banking_app.service;

import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;

import com.banking.banking_app.util.JwtUtil;

import io.jsonwebtoken.Claims;

public class JwtService {
	
	
	private final JwtUtil jwtUtil;

	public JwtService(JwtUtil jwtUtil) {
		this.jwtUtil = jwtUtil;
	}
	
	public String generateToken(String username) {
		return jwtUtil.generateToken(username);
	}
	
	public String generateToken(UserDetails userDetails) {
		return jwtUtil.generateToken(userDetails.getUsername());
	}
	
	public String extractUsername(String username) {
		return jwtUtil.extractUsername(username);
	}
	
	public boolean isTokenValid(String token,UserDetails userDetails) {
		if(token==null || userDetails==null ) return false;
		String username =extractUsername(token);
		return (username !=null&& username.equals(userDetails.getUsername())&& !isTokenExpired(token));
	}
	
	public Date extractExpiration(String token) {
		return jwtUtil.extractClaim(token, Claims -> Claims.getExpiration());
	}
	
	public boolean isTokenExpired(String token) {
		try {
			Date exp = extractExpiration(token);
			return exp.before(new Date());
		} catch (Exception e) {
			// TODO: handle exception
			return true;
		}
	}
	
	

}
