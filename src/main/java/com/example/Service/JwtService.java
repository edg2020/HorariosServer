package com.example.Service;

import com.example.Model.Session;
import io.github.cdimascio.dotenv.Dotenv;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey secretKey;

    public JwtService() {
        Dotenv dotenv = Dotenv.load();

        String secret = dotenv.get("JWT_SECRET");

        byte[] keyBytes = Decoders.BASE64.decode(secret);

        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(Long id, String username, String role) {
        return Jwts.builder()
                .subject(id.toString())
                .claim("username", username)
                .claim("role", role)
                .issuedAt(new Date())
                .expiration(
                        new Date(System.currentTimeMillis() + 86400000)
                )
                .signWith(secretKey)
                .compact();
    }

    public Session verifyAndExtract(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

            Session session = new Session();

            session.setId(Long.parseLong(claims.getSubject()));
            session.setUsername(claims.get("username", String.class));
            session.setRole(claims.get("role", String.class));

            return session;
        } catch (Exception e) {
            return null;
        }
    }
}