package com.sesame.prospection.repository;

import com.sesame.prospection.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IClientRepository extends JpaRepository<Client, Long> {
    public Client findByEmail(String email);
}
