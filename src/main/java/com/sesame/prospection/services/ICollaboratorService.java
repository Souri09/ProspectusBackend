package com.sesame.prospection.services;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.Company;
import com.sesame.prospection.entities.Contact;
import com.sesame.prospection.entities.Objectif;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface ICollaboratorService {
    /*public Collaborator addCollaborator(Collaborator collaborator);*/
    public Collaborator updateCollaborator(Collaborator collaborator);
    public void deleteCollaborator(Collaborator collaborator);
    public List<Collaborator> getCollaborators();
    public Collaborator getCollaboratorById(Long id);
    public Collaborator addObjectifToCollaborator(String matricule, Objectif objectif);
    public List<Objectif> getObjectifsByCollaborator(String matricule);
    /*public List<Contact> getContactsByCollaborator(String matricule);*/
    /*public List<Company> getAllCompaniesByCollaborator(String matricule);*/
    public Collaborator getCollboratorByEmail(String email);
    public Collaborator addCollaborator(Collaborator collaborator, HttpServletRequest request);
    public void reserveCompany(String companyDenomination, String collaboratorMatricule);
}
