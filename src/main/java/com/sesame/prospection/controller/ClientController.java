package com.sesame.prospection.controller;

import com.sesame.prospection.dto.AuthRequest;
import com.sesame.prospection.dto.AuthResponse;
import com.sesame.prospection.entities.Client;
import com.sesame.prospection.security.AuthService;
import com.sesame.prospection.services.IClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ClientController {
    @Autowired
    IClientService clientService;
    @Autowired
    private AuthService authenticationService;
    @PostMapping("addClient")
    public Client add(@RequestBody Client client) {
        return clientService.add(client);
    }

    @GetMapping("getAllClients")
    public List<Client> getAllClients() {
        return clientService.findAll();
    }

    /*@PostMapping("authenticate")
    public ResponseEntity<AuthResponse> authenticate(@RequestBody AuthRequest request) {
        Map<String, String> tokens = authenticationService.authenticate(request.getEmail(), request.getPassword());
        AuthResponse response = new AuthResponse(tokens.get("access_token"), tokens.get("refresh_token"));
        return ResponseEntity.ok(response);
    }*/
    @PostMapping("/authenticate")
    public ResponseEntity<AuthResponse> authenticate(@RequestBody AuthRequest request) {
        AuthResponse response = authenticationService.authenticate(request.getEmail(), request.getPassword());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refreshToken(@RequestBody Map<String, String> request) {
        try {
            String refreshToken = request.get("refresh");
            System.out.println(refreshToken);
            AuthResponse response = authenticationService.refreshAccessToken(refreshToken);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).build();
        }
    }
    @GetMapping("/getClient")
    public Client getClient(@RequestParam("email") String email) {
        return clientService.findByEmail(email);

    }

}
