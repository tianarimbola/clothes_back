package com.example.clothes.repository;

import com.example.clothes.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository pour l'entité User
 * Il permet d'accéder à la base de données pour les utilisateurs
 * JpaRepository fournit les opérations CRUD basiques (Create, Read, Update, Delete)
 */
@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    
    /**
     * Trouve un utilisateur par son nom d'utilisateur
     * @param username le nom d'utilisateur à chercher
     * @return Optional contenant l'utilisateur s'il existe
     */
    Optional<User> findByUsername(String username);
    
    /**
     * Trouve un utilisateur par son email
     * @param email l'email à chercher
     * @return Optional contenant l'utilisateur s'il existe
     */
    Optional<User> findByEmail(String email);
    
    /**
     * Vérifie si un utilisateur existe par son nom d'utilisateur
     * @param username le nom d'utilisateur à vérifier
     * @return true si l'utilisateur existe, false sinon
     */
    boolean existsByUsername(String username);
    
    /**
     * Vérifie si un utilisateur existe par son email
     * @param email l'email à vérifier
     * @return true si l'email existe, false sinon
     */
    boolean existsByEmail(String email);
}
