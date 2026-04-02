package com.example.clothes.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;

// @RestController : Annotation qui combine @Controller et @ResponseBody
// Cela signifie que tous les retours de méthodes seront convertis en JSON/XML automatiquement
@RestController
// @CrossOrigin : Permet aux requêtes depuis http://localhost:4200 (le front-end Angular) d'accéder à ces API
@CrossOrigin(origins = "http://localhost:4200")
// @RequestMapping : Définit le chemin de base pour TOUTES les méthodes de ce contrôleur (/api/uploads)
@RequestMapping("/api/uploads")
public class ImageController {

    // @Value : Injecte la valeur depuis application.properties
    // Si "file.upload-dir" n'existe pas, utilise "uploads/images" par défaut
    // Cette variable contient le chemin du dossier où on va sauvegarder les images
    @Value("${file.upload-dir:uploads/images}")
    private String uploadDir;

    // ========== MÉTHODE 1 : UPLOADER UNE IMAGE ==========
    // @PostMapping("/images") : Cette méthode répond aux requêtes POST sur /api/uploads/images
    @PostMapping("/images")
    public ResponseEntity<?> uploadImage(@RequestParam("file") MultipartFile file) {
        // @RequestParam("file") : Récupère le fichier envoyé par le formulaire
        // MultipartFile : Objet Spring qui représente un fichier uploadé
        
        // ÉTAPE 1 : Vérifier que le fichier n'est pas vide
        if (file == null || file.isEmpty()) {
            // badRequest() = HTTP 400 : La requête est mal formée
            return ResponseEntity.badRequest().body("Fichier vide");
        }
        
        // ÉTAPE 2 : Récupérer le nom du fichier original et nettoyer les caractères dangereux
        // Par exemple : "../malicious.jpg" devient "malicious.jpg"
        String originalFilename = StringUtils.cleanPath(file.getOriginalFilename());
        
        try {
            // ÉTAPE 3 : Créer le chemin absolu du dossier d'upload et le normaliser
            // toAbsolutePath() : Convertit le chemin en chemin absolu (ex: C:\projet\loads\images)
            // normalize() : Supprime les ".." et "." inutiles
            Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
            
            // ÉTAPE 4 : Créer le dossier s'il n'existe pas
            // createDirectories() : Crée tous les dossiers intermédiaires nécessaires
            Files.createDirectories(uploadPath);

            // ÉTAPE 5 : Générer un nom de fichier unique pour éviter les conflits
            // System.currentTimeMillis() : Le temps en millisecondes depuis 1970
            // Exemple : "1705419634521-monimage.jpg"
            String filename = System.currentTimeMillis() + "-" + originalFilename;
            
            // ÉTAPE 6 : Créer le chemin complet de destination
            // resolve(filename) : Ajoute le nom de fichier au chemin du dossier
            // Exemple : C:\projet\loads\images\1705419634521-monimage.jpg
            Path destination = uploadPath.resolve(filename);
            
            // ÉTAPE 7 : Copier le fichier reçu vers le dossier d'upload
            // file.getInputStream() : Récupère le contenu du fichier
            // REPLACE_EXISTING : Si le fichier existe déjà, on le remplace
            Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);

            // ÉTAPE 8 : Préparer la réponse à envoyer au client (en JSON)
            Map<String, String> body = new HashMap<>();
            body.put("filename", filename);  // Le nom du fichier sauvegardé
            body.put("url", "/api/uploads/images/" + filename);  // L'URL pour accéder au fichier

            // ÉTAPE 9 : Envoyer la réponse avec le statut HTTP 201 (CREATED)
            // 201 : signifie "Ressource créée avec succès"
            return ResponseEntity.status(HttpStatus.CREATED).body(body);
        } catch (IOException ex) {
            // Si une erreur d'entrée/sortie se produit
            // INTERNAL_SERVER_ERROR = HTTP 500 : Erreur serveur
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur lors de la sauvegarde: " + ex.getMessage());
        }
    }

    // ========== MÉTHODE 2 : TÉLÉCHARGER UNE IMAGE ==========
    // @GetMapping("/images/{filename:.+}") : Cette méthode répond aux requêtes GET
    // {filename:.+} : C'est une variable dans l'URL. Le ".+" accepte tout caractère (y compris les points)
    // Exemple : /api/uploads/images/1705419634521-monimage.jpg
    @GetMapping("/images/{filename:.+}")
    public ResponseEntity<Resource> serveImage(@PathVariable String filename) {
        // @PathVariable : Récupère la variable "filename" de l'URL
        
        try {
            // ÉTAPE 1 : Construire le chemin complet du fichier à servir
            // resolve(filename) : Ajoute le nom du fichier au chemin du dossier
            // normalize() : Sécurité supplémentaire contre les attaques par chemin traversal
            Path file = Paths.get(uploadDir).resolve(filename).normalize();
            
            // ÉTAPE 2 : Créer un objet Resource (représentation du fichier)
            // UrlResource : Permet d'accéder au fichier via son URI
            Resource resource = new UrlResource(file.toUri());
            
            // ÉTAPE 3 : Vérifier que le fichier existe ET qu'on peut le lire
            if (!resource.exists() || !resource.isReadable()) {
                // Si le fichier n'existe pas, retourner HTTP 404 (NOT FOUND)
                return ResponseEntity.notFound().build();
            }
            
            // ÉTAPE 4 : Déterminer le type de contenu (MIME type)
            // Par exemple : "image/jpeg", "image/png", etc.
            String contentType = Files.probeContentType(file);
            
            // ÉTAPE 5 : Préparer les en-têtes HTTP de la réponse
            HttpHeaders headers = new HttpHeaders();
            // Définir le type de contenu dans les en-têtes
            // Si le type est null, utiliser APPLICATION_OCTET_STREAM (fichier binaire générique)
            headers.setContentType(contentType != null ? MediaType.parseMediaType(contentType) : MediaType.APPLICATION_OCTET_STREAM);
            
            // ÉTAPE 6 : Envoyer le fichier au client avec les en-têtes et le statut HTTP 200 (OK)
            return new ResponseEntity<>(resource, headers, HttpStatus.OK);
        } catch (MalformedURLException e) {
            // Si l'URL est mal formée
            // HTTP 500 : Erreur serveur
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        } catch (IOException e) {
            // Si une erreur d'entrée/sortie se produit
            // HTTP 500 : Erreur serveur
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
