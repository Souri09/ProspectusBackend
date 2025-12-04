package com.sesame.prospection.repository;

import com.sesame.prospection.entities.Visit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IVisitRepository extends JpaRepository<Visit, Long> {
    List<Visit> findByCollaboratorMatricule(String matricule);
}
