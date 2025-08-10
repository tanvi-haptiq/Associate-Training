package com.spring.securitytest.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.stereotype.Component;
import java.nio.charset.StandardCharsets;

import java.util.Date;
//JwtUtils
@Component
public class JwtUtils {
    //Add as Bearer Token in Authorization while hitting http://localhost:8080/posts
    private final String SECRET = "adbhj450kkjzngdjdsjdsfnjfdsn";
    public String generateToken(String username, String role) {
        return Jwts.builder()
                .setSubject(username)
                //Added ROLE_ prefix
                .claim("role", "ROLE_"+ role)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 60 * 60 * 1000)) // 1hr
                .signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
    }
    //    public Claims extractClaims(String token) {
//        return Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token).getBody();
//    }
    public Claims extractClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET.getBytes(StandardCharsets.UTF_8)) // use bytes for key
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
    public String extractUsername(String token) {
        return extractClaims(token).getSubject();
    }
    public String extractRole(String token) {
        return (String) extractClaims(token).get("role");
    }
    public boolean isTokenValid(String token) {
        try {
            return extractClaims(token).getExpiration().after(new Date());
        } catch (Exception e) {
            return false;
        }
    }
}