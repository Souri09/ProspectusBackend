package com.sesame.prospection.security;

import com.sesame.prospection.entities.Client;
import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.repository.IClientRepository;
import com.sesame.prospection.repository.ICollaboratorRepository;
import com.sesame.prospection.security.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private ICollaboratorRepository collaboratorRepository;
    @Autowired
    private IClientRepository clientRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
        String path = request.getServletPath();
        if ("/refresh".equals(path)) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader("Authorization");
        try {
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7); // retirer "Bearer "
                System.out.println("Token reçu : " + token);

                String email = jwtUtil.extractUsername(token);
                String role = jwtUtil.extractRole(token);

                /*if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                    Client client = clientRepository.findByEmail(email);

                    if (client != null && jwtUtil.validateToken(token, client.getEmail())) {
                        UsernamePasswordAuthenticationToken authToken =
                                new UsernamePasswordAuthenticationToken(
                                        client, null, Collections.emptyList() // tu peux ajouter les rôles ici si besoin
                                );
                        authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                        SecurityContextHolder.getContext().setAuthentication(authToken);
                    }
                }*/
                if (SecurityContextHolder.getContext().getAuthentication() == null) {
                    if ("CLIENT".equals(role)) {
                        Client client = clientRepository.findByEmail(email);
                        if (client != null && jwtUtil.validateToken(token, client.getEmail())) {
                            UsernamePasswordAuthenticationToken authToken =
                                    new UsernamePasswordAuthenticationToken(client, null, Collections.emptyList());
                            authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                            SecurityContextHolder.getContext().setAuthentication(authToken);
                        }
                    } else {
                        // C’est un User
                        Collaborator collaborator = collaboratorRepository.findByEmail(email);
                        if (collaborator != null && jwtUtil.validateToken(token, collaborator.getEmail())) {
                            UsernamePasswordAuthenticationToken authToken =
                                    new UsernamePasswordAuthenticationToken(collaborator, null, Collections.emptyList());
                            authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                            SecurityContextHolder.getContext().setAuthentication(authToken);
                        }
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur dans JwtFilter : " + e.getMessage());
        }
        filterChain.doFilter(request, response);
    }
}
