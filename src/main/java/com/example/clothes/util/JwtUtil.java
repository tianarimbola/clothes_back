package com.example.clothes.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

/**
 * Classe utilitaire pour gérer les tokens JWT
 * JWT = JSON Web Token - c'est un format de token sécurisé pour l'authentification
 * 
 * Fonctionnement :
 * 1. Lors du login, un token est généré contenant les infos de l'utilisateur
 * 2. Ce token est signé avec une clé secrète
 * 3. Le client envoie ce token dans chaque requête (header: Authorization: Bearer TOKEN)
 * 4. Le serveur valide le token avant de traiter la requête
 */
@Component
public class JwtUtil {
    
    // Clé secrète pour signer les tokens - À CHANGER EN PRODUCTION
    // Plus la clé est longue, plus c'est sécurisé
    @Value("${jwt.secret:votre_clé_secrète_très_longue_et_sécurisée_de_256bits_minimum}")
    private String jwtSecret;
    
    // Durée de validité du token en millisecondes (24 heures)
    @Value("${jwt.expiration:86400000}")
    private long jwtExpirationMs;
    
    /**
     * Génère un token JWT pour un utilisateur
     * @param username le nom d'utilisateur
     * @param role le rôle de l'utilisateur (ADMIN, USER, etc.)
     * @return le token JWT généré
     */
    public String generateToken(String username, String role) {
        // Calcul de la date d'expiration (actuelle + durée de validité)
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpirationMs);
        
        // Création de la clé secrète (la clé doit faire minimum 256 bits = 32 caractères)
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
        
        // Construction et signature du token
        return Jwts.builder()
                // Le sujet du token (identifiant unique - généralement l'username ou l'ID)
                .subject(username)
                // Ajout du rôle en tant que claim (données supplémentaires)
                .claim("role", role)
                // Date de création du token
                .issuedAt(now)
                // Date d'expiration du token
                .expiration(expiryDate)
                // Signature du token avec la clé secrète et l'algorithme HS512
                .signWith(key, SignatureAlgorithm.HS512)
                // Compact le token en string
                .compact();
    }
    
    /**
     * Récupère le username à partir du token JWT
     * @param token le token JWT
     * @return le username extrait du token
     */
    public String getUsernameFromToken(String token) {
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
        Claims claims = Jwts.parser()
                .setSigningKey(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.getSubject();
    }
    
    /**
     * Récupère le rôle à partir du token JWT
     * @param token le token JWT
     * @return le rôle extrait du token
     */
    public String getRoleFromToken(String token) {
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
        Claims claims = Jwts.parser()
                .setSigningKey(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.get("role", String.class);
    }
    
    /**
     * Vérifie si un token JWT est valide
     * @param token le token à valider
     * @return true si le token est valide, false sinon
     */
    public boolean validateToken(String token) {
        try {
            SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
            Jwts.parser()
                    .setSigningKey(key)
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            // Si n'importe quelle exception est levée, le token n'est pas valide
            System.out.println("Token invalide: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Récupère la date d'expiration du token
     * @param token le token JWT
     * @return la date d'expiration
     */
    public Date getExpirationDateFromToken(String token) {
        SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
        Claims claims = Jwts.parser()
                .setSigningKey(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.getExpiration();
    }
    
    /**
     * Vérifie si un token est expiré
     * @param token le token à vérifier
     * @return true si le token est expiré, false sinon
     */
    public boolean isTokenExpired(String token) {
        try {
            Date expiration = getExpirationDateFromToken(token);
            return expiration.before(new Date());
        } catch (Exception e) {
            return true;
        }
    }
}
