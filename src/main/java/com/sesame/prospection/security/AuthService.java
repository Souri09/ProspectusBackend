package com.sesame.prospection.security;

import com.sesame.prospection.dto.AuthResponse;
import com.sesame.prospection.entities.Client;
import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.repository.IClientRepository;
import com.sesame.prospection.repository.ICollaboratorRepository;
import com.sesame.prospection.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.sesame.prospection.entities.Role;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {
    @Autowired
    private IClientRepository clientRepository;
    @Autowired
    private ICollaboratorRepository collaboratorRepository;
    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /* public Map<String, String> authenticate(String email, String password) {
         Client client = clientRepository.findByEmail(email);

         if (client == null || !passwordEncoder.matches(password, client.getPassword())) {
             throw new RuntimeException("Email ou mot de passe incorrect");
         }
         Map<String, String> tokens = new HashMap<>();
         tokens.put("access_token", jwtUtil.generateAccessToken(client.getEmail(), client.getRole().name()));
         tokens.put("refresh_token", jwtUtil.generateRefreshToken(client.getEmail(), client.getRole().name()));

         return tokens;
     }
     public AuthResponse refreshAccessToken(String refreshToken) {
         if (refreshToken == null || refreshToken.isEmpty()) {
             throw new RuntimeException("Refresh token manquant");
         }
         String email = jwtUtil.extractUsername(refreshToken);
         Client client = clientRepository.findByEmail(email);
         if (client == null || !jwtUtil.validateToken(refreshToken, client.getEmail())) {
             throw new RuntimeException("Refresh token invalide ou client introuvable");
         }
         String newAccessToken = jwtUtil.generateAccessToken(client.getEmail(), client.getRole().name());
         return new AuthResponse(newAccessToken, refreshToken);
     }*/
    public AuthResponse authenticate(String email, String password) {
        // 1️⃣ Cherche dans Client
        Client client = clientRepository.findByEmail(email);
        if (client != null && passwordEncoder.matches(password, client.getPassword())) {
            String accessToken = jwtUtil.generateAccessToken(client);
            String refreshToken = jwtUtil.generateRefreshToken(client);
            System.out.println("Refresh token reçu : " + refreshToken); // debug

            return new AuthResponse(accessToken, refreshToken);

        }
        // 2️⃣ Cherche dans User
        Collaborator collaborator = collaboratorRepository.findByEmail(email);
        if (collaborator != null && passwordEncoder.matches(password, collaborator.getPassword())) {
            String accessToken = jwtUtil.generateAccessToken(collaborator);
            String refreshToken = jwtUtil.generateRefreshToken(collaborator);
            System.out.println("Refresh token reçu : " + refreshToken); // debug

            return new AuthResponse(accessToken, refreshToken);
        }

        throw new RuntimeException("Email ou mot de passe incorrect");
    }

    // 🔁 Rafraîchissement du token d’accès
    public AuthResponse refreshAccessToken(String refreshToken) {
        if (refreshToken == null || refreshToken.isEmpty()) {
            throw new RuntimeException("Refresh token manquant");
        }

        String email = jwtUtil.extractUsername(refreshToken);

        // 1️⃣ Vérifie si c’est un Client
        Client client = clientRepository.findByEmail(email);
        if (client != null && jwtUtil.validateToken(refreshToken, client.getEmail())) {
            String newAccessToken = jwtUtil.generateAccessToken(client);
            return new AuthResponse(newAccessToken, refreshToken);
        }

        // 2️⃣ Vérifie si c’est un User
        Collaborator collaborator = collaboratorRepository.findByEmail(email);
        if (collaborator != null && jwtUtil.validateToken(refreshToken, collaborator.getEmail())) {
            String newAccessToken = jwtUtil.generateAccessToken(collaborator);
            return new AuthResponse(newAccessToken, refreshToken);
        }

        throw new RuntimeException("Refresh token invalide ou utilisateur introuvable");
    }
}
