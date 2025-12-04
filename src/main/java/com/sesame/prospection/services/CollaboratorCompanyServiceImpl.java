package com.sesame.prospection.services;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.CollaboratorCompany;
import com.sesame.prospection.entities.Company;
import com.sesame.prospection.repository.ICollaboratorCompanyRepository;
import com.sesame.prospection.repository.ICollaboratorRepository;
import com.sesame.prospection.repository.ICompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CollaboratorCompanyServiceImpl implements ICollaboratorCompanyService {
    @Autowired
    ICollaboratorRepository collaboratorRepository;
    @Autowired
    ICompanyRepository companyRepository;
    @Autowired
    ICollaboratorCompanyRepository collaboratorCompanyRepository;
    @Override
    public Collaborator addCompaniesToCollaborator(String collaboratorMatricule, List<String> companyNames) {
        Collaborator collaborator = collaboratorRepository.findByMatricule(collaboratorMatricule).orElse(null);
        List<Company> companies = companyRepository.findAllByDenominationIn(companyNames);
        if (companies.isEmpty()) throw new RuntimeException("Companies non trouvées");
        for (Company company : companies) {
            CollaboratorCompany affectation = new CollaboratorCompany();
            affectation.setCollaborator(collaborator);
            affectation.setCompany(company);
            affectation.setDateAffectation(LocalDate.now());

            collaboratorCompanyRepository.save(affectation);
        }
        return collaborator;
    }

    @Override
    public List<CollaboratorCompany> getAllCollaboratorCompanies() {
        return collaboratorCompanyRepository.findAll();
    }
    @Override
    public List<Company> getCompaniesByCollaboratorMatricule(String collaboratorMatricule) {
        Collaborator collaborator = collaboratorRepository.findByMatricule(collaboratorMatricule)
                .orElseThrow(() -> new RuntimeException("Collaborateur non trouvé"));
        List<CollaboratorCompany> affectations = collaboratorCompanyRepository.findByCollaborator(collaborator);
        return affectations.stream()
                .map(CollaboratorCompany::getCompany)
                .toList();
    }
    @Override
    public List<CollaboratorCompany> getAffectationsByCollaboratorMatricule(String matricule) {
        Collaborator collaborator = collaboratorRepository.findByMatricule(matricule).orElse(null);
        return collaboratorCompanyRepository.findByCollaborator(collaborator);
    }
    @Override
    public Collaborator getCollaboratorByCompanyDenomination(String denomination) {
        Company company = companyRepository.findByDenomination(denomination);
        if (company == null) return null;
        CollaboratorCompany affectation = collaboratorCompanyRepository.findByCompany(company).orElse(null);
        if (affectation == null) return null;
        return affectation.getCollaborator();
    }





}
