package com.sesame.prospection.security;

import com.sesame.prospection.entities.Client;
import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.Collaborator;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {

    // 🔐 Clé secrète pour signer les tokens
    private final SecretKey secretKey = Keys.hmacShaKeyFor(
            "MA_CLE_TRES_LONGUE_ET_SECURISÉE_12345678901234567890".getBytes(StandardCharsets.UTF_8)
    );

    // 🔎 Extrait le username (souvent email) du token
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // 🔎 Extrait le rôle personnalisé du token
    public String extractRole(String token) {
        return extractClaim(token, claims -> claims.get("role", String.class));
    }

    // 🔎 Extrait la date d'expiration
    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    // 🔎 Méthode générique d'extraction de claims
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // 📦 Extraction de tous les claims à partir du token
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    // 📅 Vérifie si le token a expiré
    public boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // 🔐 Génère un token d’accès avec rôle et expiration 15 minutes
    /*public String generateAccessToken(String email, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 15)) // 15 min
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    // 🔁 Génère un refresh token avec expiration 7 jours
    public String generateRefreshToken(String email, String role) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 7)) // 7 jours
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }*/
    // 🔐 Génère un access token pour un Client
    public String generateAccessToken(Client client) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", "CLIENT");

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(client.getEmail())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 15)) // 15 min
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    // 🔐 Génère un access token pour un User
    public String generateAccessToken(Collaborator collaborator) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", collaborator.getFonction().name());
        claims.put("clientId", collaborator.getClient().getId()); // Utile pour savoir à quel client il appartient

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(collaborator.getEmail())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 15)) // 15 min
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    public String generateRefreshToken(Client client) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", "CLIENT");

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(client.getEmail())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 7)) // 7 jours
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    // 🔐 Génère un access token pour un User
    public String generateRefreshToken(Collaborator collaborator) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", collaborator.getRole().name());
        claims.put("clientId", collaborator.getClient().getId()); // Utile pour savoir à quel client il appartient

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(collaborator.getEmail())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24 * 7)) // 7 jours
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }


    // ✅ Valide que le token correspond à l’utilisateur et qu’il est encore valide
    public boolean validateToken(String token, String expectedUsername) {
        final String actualUsername = extractUsername(token);
        return (actualUsername.equals(expectedUsername) && !isTokenExpired(token));
    }

    // 📥 Extrait le nom/email depuis le header Authorization
    public String extractClientName(HttpServletRequest request) {
        final String authHeader = request.getHeader("Authorization");

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7); // Remove "Bearer "
            return extractUsername(token);
        }

        return null;
    }
}
