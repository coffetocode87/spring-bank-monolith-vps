package com.banking.banking_app.util;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	private final Key key;
	private final Long expirationMs;
	public JwtUtil(@Value("${jwt.secret}") String secret,@Value("${jwt.expiration}") Long expirationMs) {
		
		this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
		this.expirationMs = expirationMs;
	}
	
	public String generateToken(String username) {
		Date now = new Date();
		Date exp = new Date(now.getTime() + expirationMs);
		return Jwts.builder().setSubject(username).setIssuedAt(now).setExpiration(exp).signWith(key).compact();
	}
	
	public String extractUsername(String token) {
		return extractClaim(token,Claims::getSubject);
	}
	
	
	public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
		Claims claims = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
		return claimsResolver.apply(claims);
		}


		public boolean validateToken(String token, String username) {
		final String u = extractUsername(token);
		return (u.equals(username) && !isTokenExpired(token));
		}


		private boolean isTokenExpired(String token) {
		return extractClaim(token, Claims::getExpiration).before(new Date());
		}
	

}
