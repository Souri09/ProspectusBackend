package com.sesame.prospection.repository;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.CollaboratorCompany;
import com.sesame.prospection.entities.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICollaboratorCompanyRepository extends JpaRepository<CollaboratorCompany, Long> {
    List<CollaboratorCompany> findByCollaborator(Collaborator collaborator);
    Optional<CollaboratorCompany> findByCompany(Company company);

}
