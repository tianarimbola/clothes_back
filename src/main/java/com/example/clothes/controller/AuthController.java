package com.example.clothes.controller;

import com.example.clothes.model.User;
import com.example.clothes.model.AuthResponse;
import com.example.clothes.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Controller pour gérer l'authentification
 * Ce controller expose les endpoints pour :
 * - LOGIN : /auth/login
 * - REGISTER : /auth/register
 * 
 * Les endpoints retournent du JSON
 */
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/auth")
public class AuthController {
    
    // Injection du service d'authentification
    private final AuthService authService;
    
    // Constructeur
    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    
    /**
     * Endpoint de LOGIN
     * 
     * URL : POST /auth/login
     * Body JSON attendu :
     * {
     *   "username": "johndoe",
     *   "password": "password123"
     * }
     * 
     * Réponse en cas de succès (200) :
     * {
     *   "token": "eyJhbGciOiJIUzUxMiJ9...",
     *   "username": "johndoe",
     *   "role": "USER",
     *   "tokenType": "Bearer"
     * }
     * 
     * Réponse en cas d'erreur (401) :
     * {
     *   "error": "Nom d'utilisateur ou mot de passe incorrect!"
     * }
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            // Appeler le service pour authentifier l'utilisateur
            AuthResponse authResponse = authService.login(
                    loginRequest.getUsername(),
                    loginRequest.getPassword()
            );
            
            // Retourner la réponse avec le token (statut 200 OK)
            return ResponseEntity.ok(authResponse);
            
        } catch (IllegalArgumentException e) {
            // Si les identifiants sont incorrects, retourner une erreur 401
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(errorResponse);
        } catch (Exception e) {
            // Pour toute autre erreur, retourner une erreur 500
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Une erreur est survenue lors de la connexion");
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResponse);
        }
    }
    
    /**
     * Endpoint d'ENREGISTREMENT (REGISTER)
     * 
     * URL : POST /auth/register
     * Body JSON attendu :
     * {
     *   "username": "johndoe",
     *   "email": "john@example.com",
     *   "password": "password123",
     *   "role": "USER"
     * }
     * 
     * Réponse en cas de succès (201) :
     * {
     *   "id": 1,
     *   "username": "johndoe",
     *   "email": "john@example.com",
     *   "role": "USER"
     * }
     * 
     * Réponse en cas d'erreur (400) :
     * {
     *   "error": "Ce nom d'utilisateur existe déjà!"
     * }
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest registerRequest) {
        try {
            // Appeler le service pour enregistrer le nouvel utilisateur
            User newUser = authService.register(
                    registerRequest.getUsername(),
                    registerRequest.getEmail(),
                    registerRequest.getPassword(),
                    registerRequest.getRole() != null ? registerRequest.getRole() : "USER"
            );
            
            // Retourner l'utilisateur créé avec le statut 201 CREATED
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(newUser);
                    
        } catch (IllegalArgumentException e) {
            // Si les données sont invalides, retourner une erreur 400
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", e.getMessage());
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(errorResponse);
        } catch (Exception e) {
            // Pour toute autre erreur, retourner une erreur 500
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Une erreur est survenue lors de l'enregistrement");
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResponse);
        }
    }
    
    /**
     * Endpoint de VALIDATION du token
     * 
     * URL : GET /auth/validate
     * Header attendu : Authorization: Bearer TOKEN_HERE
     * 
     * Réponse en cas de succès (200) :
     * {
     *   "valid": true,
     *   "username": "johndoe"
     * }
     */
    @GetMapping("/validate")
    public ResponseEntity<?> validateToken(@RequestHeader("Authorization") String token) {
        try {
            // Retirer "Bearer " du début du token si présent
            String actualToken = token.startsWith("Bearer ") ? token.substring(7) : token;
            
            // Valider le token
            if (authService.validateToken(actualToken)) {
                Map<String, Object> response = new HashMap<>();
                response.put("valid", true);
                response.put("username", "Token valide");
                return ResponseEntity.ok(response);
            } else {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("error", "Token invalide ou expiré");
                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body(errorResponse);
            }
        } catch (Exception e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Erreur lors de la validation du token");
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(errorResponse);
        }
    }
    
    /**
     * Classes internes pour recevoir les données du client
     * Ces classes représentent le JSON envoyé par le client
     */
    
    // Classe pour la requête de login
    public static class LoginRequest {
        private String username;
        private String password;
        
        // Getters et Setters
        public String getUsername() {
            return username;
        }
        
        public void setUsername(String username) {
            this.username = username;
        }
        
        public String getPassword() {
            return password;
        }
        
        public void setPassword(String password) {
            this.password = password;
        }
    }
    
    // Classe pour la requête d'enregistrement
    public static class RegisterRequest {
        private String username;
        private String email;
        private String password;
        private String role;
        
        // Getters et Setters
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
}
