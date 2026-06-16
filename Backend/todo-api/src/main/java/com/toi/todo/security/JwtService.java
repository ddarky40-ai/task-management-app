package com.toi.todo.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

// Ce service gere toute la logique JWT :
// - Generer un token apres login
// - Lire l'email depuis un token
// - Verifier qu'un token est valide et non expire
@Service
public class JwtService {

    // @Value lit la valeur depuis application.properties
    // C'est l'equivalent de os.getenv() en Python
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    // Genere la cle de signature a partir du secret en base64
    private SecretKey getSigningKey() {
        byte[] keyBytes = Base64.getDecoder().decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // Genere un token JWT pour un utilisateur
    // Le token contient : l'email (subject), la date de creation, la date d'expiration
    // C'est l'equivalent de AccessToken.for_user(user) en Django simplejwt
    public String generateToken(String email) {
        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSigningKey())
                .compact();
    }

    // Extrait toutes les donnees (claims) contenues dans le token
    // Un claim = une donnee stockee dans le token (email, date expiration, etc.)
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // Extrait l'email (subject) du token
    public String extractEmail(String token) {
        return extractAllClaims(token).getSubject();
    }

    // Verifie si le token est encore valide (non expire)
    public boolean isTokenValid(String token) {
        try {
            return extractAllClaims(token).getExpiration().after(new Date());
        } catch (Exception e) {
            // Si le token est malforme ou la signature invalide, retourne false
            return false;
        }
    }
}