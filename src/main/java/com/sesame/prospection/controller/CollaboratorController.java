package com.sesame.prospection.controller;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.Company;
import com.sesame.prospection.entities.Contact;
import com.sesame.prospection.entities.Objectif;
import com.sesame.prospection.services.ICollaboratorService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@CrossOrigin(origins = "*", allowedHeaders = "*")

public class CollaboratorController {
    @Autowired
    private ICollaboratorService collaboratorService;

    /*@PostMapping("/addCollaborator")
    public Collaborator addCollaborator(@RequestBody Collaborator collaborator) {
        return collaboratorService.addCollaborator(collaborator);
    }*/
    @PostMapping("/addUser")
    public Collaborator addCollaborator(@RequestBody Collaborator collab, HttpServletRequest request) {
        return collaboratorService.addCollaborator(collab, request);
    }
    @PutMapping("/updateCollaborator")
    public Collaborator updateCollaborator(@RequestBody Collaborator collaborator) {
        return collaboratorService.updateCollaborator(collaborator);
    }
    @GetMapping("/getCollaboratorById")
    public Collaborator getCollaboratorById(@RequestParam Long id) {
        return collaboratorService.getCollaboratorById(id);
    }
    @GetMapping("/getAllColaborators")
    public List<Collaborator> getCollaborators() {
        return collaboratorService.getCollaborators();
    }
    @DeleteMapping("/deleteCollaborator")
    public void deleteCollaboratorById(@RequestBody Collaborator collaborator) {
        collaboratorService.deleteCollaborator(collaborator);
    }
    /*@PutMapping("/addCompaniesToCollaborator")
    public Collaborator addCompaniesToCollaborator(@RequestParam String matricule,
                                                   @RequestBody List<String> companyNames){
        return collaboratorService.addCompaniesToCollaborator(matricule,companyNames);
    }*/
    @PutMapping("/addObjectivesToCollaborator")
    public Collaborator addObjectiveToCollaborator(@RequestParam String matricule,
                                                   @RequestBody Objectif objective){
        return collaboratorService.addObjectifToCollaborator(matricule,objective);
    }
    @GetMapping("/objectifs")
    public List<Objectif> getObjectifsByCollaborator(@RequestParam String matricule) {
        return collaboratorService.getObjectifsByCollaborator(matricule);
    }

    /*@GetMapping("/contacts")
    public List<Contact> getContactsByCollaborator(@RequestParam String matricule) {
        return collaboratorService.getContactsByCollaborator(matricule);
    }*/
    /*@GetMapping("/getCompaniesByCollaborator")
    public List<Company> getCompaniesByCollaborator(@RequestParam String matricule) {
        return collaboratorService.getAllCompaniesByCollaborator(matricule);
    }*/
    @GetMapping("/getCollab")
    public Collaborator getCollab(@RequestParam String email) {
        return collaboratorService.getCollboratorByEmail(email);
    }
    @PutMapping("/reserve")
    public void reserveCompany(
            @RequestParam String companyDenomination,
            @RequestParam String collaboratorMatricule) {

        // Appelle le service qui réserve et envoie les mails
        collaboratorService.reserveCompany(companyDenomination, collaboratorMatricule);

        // Pas de return, Spring Boot renvoie automatiquement 200 OK avec body vide
    }



}
