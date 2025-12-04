package com.sesame.prospection.repository;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.Contact;
import com.sesame.prospection.entities.Fonction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICollaboratorRepository extends JpaRepository<Collaborator, Long> {
    public Optional<Collaborator> findByMatricule(String matricule);
    public Collaborator findByEmail(String email);
    public List<Collaborator> findByFonction(Fonction fonction);

}
