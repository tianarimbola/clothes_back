package com.example.clothes.service;

import com.example.clothes.model.User;
import com.example.clothes.model.AuthResponse;

/**
 * Interface du service d'authentification
 * Elle définit les contrats (méthodes) que le service d'auth doit implémenter
 * 
 * Avantages de l'interface :
 * - Abstraction : on définit QUOI faire, pas COMMENT le faire
 * - Flexibilité : facile à changer l'implémentation
 * - Testabilité : facile de créer des implémentations de test
 */
public interface AuthService {
    
    /**
     * Enregistre un nouvel utilisateur
     * @param username le nom d'utilisateur
     * @param email l'email de l'utilisateur
     * @param password le mot de passe en clair (sera hashé)
     * @param role le rôle de l'utilisateur (ADMIN, USER)
     * @return l'utilisateur créé
     */
    User register(String username, String email, String password, String role);
    
    /**
     * Authentifie un utilisateur
     * @param username le nom d'utilisateur
     * @param password le mot de passe en clair
     * @return un objet AuthResponse contenant le token JWT
     * @throws IllegalArgumentException si les identifiants sont invalides
     */
    AuthResponse login(String username, String password) throws IllegalArgumentException;
    
    /**
     * Récupère un utilisateur par son nom d'utilisateur
     * @param username le nom d'utilisateur
     * @return l'utilisateur trouvé
     */
    User findByUsername(String username);
    
    /**
     * Valide un token JWT
     * @param token le token à valider
     * @return true si le token est valide
     */
    boolean validateToken(String token);
}
