package com.sesame.prospection.services;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.CollaboratorCompany;
import com.sesame.prospection.entities.Company;

import java.util.List;

public interface ICollaboratorCompanyService {
    public Collaborator addCompaniesToCollaborator(String collaboratorMatricule, List<String> companyNames);
    public List<CollaboratorCompany> getAllCollaboratorCompanies();
    public List<Company> getCompaniesByCollaboratorMatricule(String collaboratorMatricule);
    public List<CollaboratorCompany> getAffectationsByCollaboratorMatricule(String matricule);
    public Collaborator getCollaboratorByCompanyDenomination(String denomination);
    }
