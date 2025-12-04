package com.sesame.prospection.services;

import com.sesame.prospection.entities.Client;

import java.util.List;

public interface IClientService {
    public Client add(Client client);
    public List<Client> findAll();
    public Client findByEmail(String email);
}
