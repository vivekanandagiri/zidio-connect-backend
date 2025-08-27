package com.example.zidio.security;

import java.nio.charset.StandardCharsets; // Import for StandardCharsets
import java.security.Key; // Import for Key
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys; // Import for Keys utility class

@Component
public class JWTUtil {

    // It's crucial for security:
    // 1. Make this key much longer and more complex for production.
    // 2. Load it from environment variables or a secure configuration, NOT hardcode it.
	private final String SECRET_STRING = "aVeryLongAndMuchMoreSecureSecretKeyForYourZidioApplication12345";
    
    // Store the generated Key object to avoid regenerating it for every token
    private final Key SECRET_KEY; 

    public JWTUtil() {
        // Initialize the Key once when the bean is created
        this.SECRET_KEY = Keys.hmacShaKeyFor(SECRET_STRING.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String email, String role) {
        // Token expiration: 1 hour (3600 * 1000 milliseconds)
        // Adjust this duration based on your application's security requirements.
        long expirationTimeMillis = System.currentTimeMillis() + 3600 * 1000; 

        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(expirationTimeMillis))
                // Use the Key object directly for signing
                .signWith(SECRET_KEY, SignatureAlgorithm.HS256) 
                .compact();
    }

public String extractEmail(String token) {
	return getClaims(token).getSubject();
	
}
@SuppressWarnings("deprecation")
public Claims getClaims(String token) {
	return Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
}
    
    // You can also add validation methods if you had them commented out:
    // public Boolean validateToken(String token, String email) {
    //     final String username = extractUsername(token);
    //     return (username.equals(email) && !isTokenExpired(token));
    // }

    // private Boolean isTokenExpired(String token) {
    //     return Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token).getBody().getExpiration().before(new Date());
    // }
}