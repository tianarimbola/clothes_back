package com.example.clothes.service.Impl;

import com.example.clothes.model.User;
import com.example.clothes.model.AuthResponse;
import com.example.clothes.repository.UserRepository;
import com.example.clothes.service.AuthService;
import com.example.clothes.util.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Implémentation du service d'authentification
 * Cette classe gère la logique métier pour l'authentification
 * 
 * Ici on implémente les méthodes définies dans l'interface AuthService
 * C'est là qu'on fait le vrai travail d'authentification
 */
@Service
public class AuthServiceImpl implements AuthService {
    
    // Injection du repository pour accéder à la base de données
    private final UserRepository userRepository;
    
    // Injection de l'utilitaire JWT pour gérer les tokens
    private final JwtUtil jwtUtil;
    
    // Encoder pour hasher les mots de passe
    // BCrypt est un algorithme sécurisé qui ajoute du "salt" pour plus de sécurité
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    
    // Constructeur pour l'injection de dépendances
    public AuthServiceImpl(UserRepository userRepository, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
    }
    
    /**
     * Enregistre un nouvel utilisateur
     * 
     * Étapes :
     * 1. Vérifier que le username n'existe pas déjà
     * 2. Vérifier que l'email n'existe pas déjà
     * 3. Hasher le mot de passe (ne jamais stocker le mot de passe en clair!)
     * 4. Créer et sauvegarder l'utilisateur en base de données
     */
    @Override
    public User register(String username, String email, String password, String role) {
        
        // Vérification : est-ce que ce username existe déjà?
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Ce nom d'utilisateur existe déjà!");
        }
        
        // Vérification : est-ce que cet email existe déjà?
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Cet email est déjà utilisé!");
        }
        
        // Création d'un nouvel utilisateur
        User newUser = new User();
        newUser.setUsername(username);
        newUser.setEmail(email);
        
        // IMPORTANT : Hasher le mot de passe avant de le sauvegarder
        // BCrypt rend le mot de passe impossible à récupérer (c'est irréversible)
        // BCrypt ajoute aussi du "salt" qui rend les attaques par dictionnaire inefficaces
        String hashedPassword = passwordEncoder.encode(password);
        newUser.setPassword(hashedPassword);
        newUser.setRole(role);
        
        // Sauvegarder l'utilisateur en base de données
        return userRepository.save(newUser);
    }
    
    /**
     * Authentifie un utilisateur et retourne un token JWT
     * 
     * Étapes :
     * 1. Chercher l'utilisateur par son username
     * 2. Vérifier que le mot de passe correspond (comparaison avec le hash)
     * 3. Générer un token JWT
     * 4. Retourner le token et les infos de l'utilisateur
     */
    @Override
    public AuthResponse login(String username, String password) throws IllegalArgumentException {
        
        // Chercher l'utilisateur en base de données
        Optional<User> userOptional = userRepository.findByUsername(username);
        
        // Si l'utilisateur n'existe pas, lever une exception
        if (userOptional.isEmpty()) {
            throw new IllegalArgumentException("Nom d'utilisateur ou mot de passe incorrect!");
        }
        
        User user = userOptional.get();
        
        // Vérifier que le mot de passe en clair correspond au hash en base de données
        // passwordEncoder.matches() compare le mot de passe en clair avec le hash
        // Si ça ne correspond pas, c'est que le mot de passe est faux
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Nom d'utilisateur ou mot de passe incorrect!");
        }
        
        // SUCCÈS! Générer un token JWT pour cet utilisateur
        // Le token contient le username et le rôle
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        
        // Créer et retourner la réponse avec le token
        return new AuthResponse(token, user.getUsername(), user.getRole());
    }
    
    /**
     * Trouve un utilisateur par son username
     */
    @Override
    public User findByUsername(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        return user.orElse(null);
    }
    
    /**
     * Valide un token JWT
     */
    @Override
    public boolean validateToken(String token) {
        return jwtUtil.validateToken(token);
    }
}
