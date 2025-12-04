package com.sesame.prospection.services;

import com.sesame.prospection.entities.Client;
import com.sesame.prospection.entities.Role;
import com.sesame.prospection.repository.IClientRepository;
import com.sesame.prospection.services.IClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientServiceImpl implements IClientService {
    @Autowired
    IClientRepository clientRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;  // injection du PasswordEncoder


    @Override
    public Client add(Client client) {
        // Encoder le mot de passe avant sauvegarde
        String encodedPassword = passwordEncoder.encode(client.getPassword());
        client.setPassword(encodedPassword);
        if (client.getRole() == null) {
            client.setRole(Role.CLIENT); // Role.CLIENT est la valeur enum par défaut
        }
        return clientRepository.save(client);
    }
    @Override
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @Override
    public Client findByEmail(String email) {
        return clientRepository.findByEmail(email);
    }


}
