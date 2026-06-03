package com.example.b1;

import io.jsonwebtoken.Jwts;
import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class MovieTicketJwtExample {

    public static void main(String[] args) {
        // Tạo Secret Key cho HS256
        SecretKey key = Jwts.SIG.HS256.key().build();

        // Định nghĩa claims
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", 123L);
        claims.put("roles", "USER");

        Date now = new Date();
        Date expiration = new Date(now.getTime() + 3600 * 1000); // 1 giờ

        // Xây dựng JWT
        String jwtToken = Jwts.builder()
                .claims(claims)
                .subject("user@movieticket.com")
                .issuedAt(now)
                .expiration(expiration)
                .signWith(key)
                .compact();

        System.out.println("Generated JWT: " + jwtToken);

        // Xác minh
        try {
            var claimsBody = Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseClaimsJws(jwtToken)
                    .getPayload();

            System.out.println("JWT is valid and verified!");
            System.out.println("Subject: " + claimsBody.getSubject());
            System.out.println("User ID: " + claimsBody.get("userId", Long.class));
            System.out.println("Roles: " + claimsBody.get("roles", String.class));
        } catch (Exception e) {
            System.err.println("Invalid JWT: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
