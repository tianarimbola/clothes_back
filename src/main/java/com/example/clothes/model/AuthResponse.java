package com.example.clothes.model;

/**
 * Classe de réponse pour le login
 * Elle contient le token JWT et les informations de l'utilisateur
 * Cette classe est retournée après une connexion réussie
 */
public class AuthResponse {
    
    // Le token JWT qui sera utilisé pour les futures requêtes
    private String token;
    
    // Le username de l'utilisateur connecté
    private String username;
    
    // Le rôle de l'utilisateur (ADMIN, USER, etc.)
    private String role;
    
    // Le type de token (généralement "Bearer")
    private String tokenType = "Bearer";
    
    // Constructeur vide
    public AuthResponse() {}
    
    // Constructeur avec tous les paramètres
    public AuthResponse(String token, String username, String role) {
        this.token = token;
        this.username = username;
        this.role = role;
    }

    // Getters et Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }
}
