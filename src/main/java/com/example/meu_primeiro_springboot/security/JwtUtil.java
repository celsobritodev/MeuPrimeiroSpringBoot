package com.example.meu_primeiro_springboot.security;

import java.util.Date;

import javax.crypto.SecretKey;

import io.jsonwebtoken.Jwts;

public class JwtUtil {
	
	private static final SecretKey secretKey = Jwts.SIG.HS256.key().build();
	private static final long EXPIRATION_TIME = 864000000;
	
	
	 public static String generateToken(String username) {
	        return Jwts.builder()
	                .subject(username) // Substitui setSubject()
	                .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME)) // Substitui setExpiration()
	                .signWith(secretKey) // Remove SignatureAlgorithm - a chave já define o algoritmo
	                .compact();
	    }
	 
	 
	 public static String extractUsername(String token) {
		 return Jwts.parser()
				 .verifyWith(secretKey) // Substitui setSigningKey()
	             .build()
	             .parseSignedClaims(token) // Substitui parseClaimsJws()
	             .getPayload()
	             .getSubject(); // CORREÇÃO: getSubject() em vez de setSubject()
	 }
	 
	 
	 public static boolean validateToken(String token) {
		 try {
			Jwts.parserBuilder
		} catch ( e) {
			// TODO: handle exception
		}
	 }
	

}
