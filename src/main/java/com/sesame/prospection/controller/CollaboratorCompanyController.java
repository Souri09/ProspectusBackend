package com.sesame.prospection.controller;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.CollaboratorCompany;
import com.sesame.prospection.entities.Company;
import com.sesame.prospection.services.ICollaboratorCompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class CollaboratorCompanyController {
    @Autowired
    ICollaboratorCompanyService collaboratorCompanyService;

    @PostMapping("/addCompaniesToCollaborator")
    public Collaborator addCompaniesToCollaborator(
            @RequestParam String collaboratorMatricule,
            @RequestBody List<String> companyNames) {

        Collaborator collaborator = collaboratorCompanyService.addCompaniesToCollaborator(collaboratorMatricule, companyNames);
        return collaborator;
    }

    @GetMapping("/getAllCollaboratorCompanies")
    public List<CollaboratorCompany> getAllCollaboratorCompanies() {
        return collaboratorCompanyService.getAllCollaboratorCompanies();
    }
    @GetMapping("/getCompaniesByCollaborator")
    public List<Company> getCompaniesByCollaborator(
            @RequestParam String matricule) {
        List<Company> companies = collaboratorCompanyService.getCompaniesByCollaboratorMatricule(matricule);
        return companies;
    }
    @GetMapping("/getAffectationsByMatricule")
    public List<CollaboratorCompany> getAffectationsByMatricule(
            @RequestParam String matricule) {
        List<CollaboratorCompany> affectations =
                collaboratorCompanyService.getAffectationsByCollaboratorMatricule(matricule);
        return affectations;
    }
    @GetMapping("/getAssignedCollab")
    public Collaborator getCollaboratorByCompanyDenomination(
            @RequestParam String denomination) {
        return collaboratorCompanyService.getCollaboratorByCompanyDenomination(denomination);
    }
}
