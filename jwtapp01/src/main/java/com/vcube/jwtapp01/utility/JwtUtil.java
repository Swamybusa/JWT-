package com.vcube.jwtapp01.utility;

import java.util.Date;

import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.SignatureAlgorithm;

public class JwtUtil {

	private static final String SECRET_KEY = "mysecretkey12345mysecretkey12345mysecretkey12345";
//	private static String secretKey = "mysecretKeymysecretKeymysecretKeymysecretKeymysecretKeymysecretKey";

	public static String generateToken(String username) {
		return Jwts.builder().setSubject(username).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 10))// 10 min
				.signWith(SignatureAlgorithm.HS256, SECRET_KEY).compact();
	}

	public static String extractUsername(String token) {
		return Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody().getSubject();
	}

	public static boolean validateToken(String token) {
		try {
			Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token);
			return true;
		} catch (Exception e) {
			return false;
		}
	}
//	public static String generateToken(String username) {
//		return Jwts.builder()
//					.setSubject(username)
//					.setIssuedAt(new Date())
//					 .setExpiration(new Date(System.currentTimeMillis()+
//							   1000*60*10))//10 min
//					   .signWith(SignatureAlgorithm.HS256,secretKey)
//					   .compact();

//		return Keys.hmacShaKeyFor(secretKey.getBytes());

//	}

}