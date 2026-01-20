package com.harmonia.controller;

import com.harmonia.entity.User;
import com.harmonia.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        // Vérifier si l'email existe déjà
        if (userService.getUserByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("Email déjà utilisé");
        }

        // Encoder le mot de passe
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        // Sauvegarder l'utilisateur
        User savedUser = userService.createUser(user);
        
        // Retourner la réponse sans le mot de passe
        savedUser.setPassword(null);
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> loginRequest) {
        String email = loginRequest.get("email");
        String password = loginRequest.get("password");
        
        // Vérifier si l'utilisateur existe
        return userService.getUserByEmail(email)
                .filter(user -> passwordEncoder.matches(password, user.getPassword()))
                .map(user -> {
                    // Créer un token JWT (à implémenter)
                    String token = "dummy-token"; // À remplacer par un vrai token JWT
                    
                    Map<String, Object> response = new HashMap<>();
                    response.put("token", token);
                    user.setPassword(null); // Ne pas renvoyer le mot de passe
                    response.put("user", user);
                    
                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.badRequest().body("Email ou mot de passe incorrect"));
    }
} 