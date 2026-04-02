package com.example.clothes.model;

import jakarta.persistence.*;

/**
 * Modèle User pour gérer les utilisateurs (admin/client)
 * Cette classe représente un utilisateur avec authentification
 */
@Entity
@Table(name = "users")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    // Nom d'utilisateur unique pour la connexion
    @Column(unique = true, nullable = false)
    private String username;
    
    // Email unique de l'utilisateur
    @Column(unique = true, nullable = false)
    private String email;
    
    // Mot de passe hashé (ne jamais stocker en clair)
    @Column(nullable = false)
    private String password;
    
    // Rôle de l'utilisateur (ADMIN, USER, etc.)
    @Column(nullable = false)
    private String role = "USER";
    
    // Constructeur vide requis par JPA
    public User() {}
    
    // Constructeur avec paramètres
    public User(String username, String email, String password, String role) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    // Getters et Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
