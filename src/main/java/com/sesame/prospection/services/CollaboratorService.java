package com.sesame.prospection.services;

import com.sesame.prospection.entities.*;
import com.sesame.prospection.repository.IClientRepository;
import com.sesame.prospection.repository.ICollaboratorRepository;
import com.sesame.prospection.repository.ICompanyRepository;
import com.sesame.prospection.repository.IObjectifRepository;
import com.sesame.prospection.security.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CollaboratorService implements ICollaboratorService {
    @Autowired
    ICollaboratorRepository collaboratorRepository;
    @Autowired
    IClientRepository clientRepository;
    @Autowired
    IObjectifRepository objectifRepository;
    @Autowired
    ICompanyRepository companyRepository;
    @Autowired
    JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private MailService mailService;
    private Client getClientFromRequest(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Token manquant ou invalide !");
        }

        String token = authHeader.substring(7);
        String role = jwtUtil.extractClaim(token, claims -> claims.get("role", String.class));

        Client client;
        if ("CLIENT".equals(role)) {
            String email = jwtUtil.extractUsername(token);
            client = clientRepository.findByEmail(email);
        } else {
            Long clientId = jwtUtil.extractClaim(token, claims -> claims.get("clientId", Long.class));
            client = clientRepository.findById(clientId).orElse(null);
        }

        if (client == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Client introuvable !");
        }

        return client;
    }
   /* @Override
    public Collaborator addCollaborator(Collaborator collaborator) {
        return collaboratorRepository.save(collaborator);
    }*/
   @Override
   public Collaborator addCollaborator(Collaborator collaborator, HttpServletRequest request) {
       Client client = getClientFromRequest(request);
       String encodedPassword = passwordEncoder.encode(collaborator.getPassword());
       collaborator.setPassword(encodedPassword);
       collaborator.setClient(client);
       collaborator.setRole(Role.USER);
       if (collaborator.getBranches() != null && !collaborator.getBranches().isEmpty()) {
           collaborator.setBranches(collaborator.getBranches());
       }
       collaborator.setRegimes(collaborator.getRegimes());
       collaborator.setGovernorates(collaborator.getGovernorates());
       return collaboratorRepository.save(collaborator);
   }


    @Override
    public Collaborator updateCollaborator(Collaborator collaborator) {
        return collaboratorRepository.save(collaborator);
    }

    @Override
    public void deleteCollaborator(Collaborator collaborator) {
         collaboratorRepository.delete(collaborator);
    }

    @Override
    public List<Collaborator> getCollaborators() {
        return collaboratorRepository.findAll();
    }

    @Override
    public Collaborator getCollaboratorById(Long id) {
        return collaboratorRepository.findById(id).orElse(null);
    }

    /*@Override
    public Collaborator addCompaniesToCollaborator(String collaboratorMatricule, List<String> companyNames) {
        Collaborator collaborator = collaboratorRepository.findByMatricule(collaboratorMatricule)
                .orElseThrow(() -> new RuntimeException("Collaborateur non trouvé"));

        List<Company> companies = companyRepository.findAllByDenominationIn(companyNames);
        if (companies.isEmpty()) throw new RuntimeException("Companies non trouvées");

        for (Company company : companies) {
            company.setCollaborator(collaborator); // mettre à jour le côté propriétaire
            companyRepository.save(company); // persister la modification
        }

        return collaborator;
    }*/


    @Override
    public Collaborator addObjectifToCollaborator(String matricule, Objectif objectif) {
        Collaborator collaborator = collaboratorRepository.findByMatricule(matricule).orElse(null);
        Objectif objectifSaved = objectifRepository.save(objectif);
        collaborator.getObjectifs().add(objectifSaved);
        return collaboratorRepository.save(collaborator);
    }
    @Override
    public List<Objectif> getObjectifsByCollaborator(String matricule) {
        Collaborator collaborator = collaboratorRepository.findByMatricule(matricule).orElse(null);
        if (collaborator == null) throw new RuntimeException("Collaborateur non trouvé");
        return collaborator.getObjectifs();
    }

    /*@Override
    public List<Contact> getContactsByCollaborator(String matricule) {
        Collaborator collaborator = collaboratorRepository.findByMatricule(matricule).orElse(null);
        if (collaborator == null) throw new RuntimeException("Collaborateur non trouvé");
        return collaborator.getContacts();
    }*/
    /*@Override
    public List<Company> getAllCompaniesByCollaborator(String matricule) {
        Collaborator collaborator = collaboratorRepository.findByMatricule(matricule).orElse(null);
        List<Company> companies = collaborator.getCompanies();
        return companies;
    }*/

    @Override
    public Collaborator getCollboratorByEmail(String email) {
        return collaboratorRepository.findByEmail(email);
    }
    @Override
    public void reserveCompany(String companyDenomination, String collaboratorMatricule) {
        Collaborator collaborator = collaboratorRepository.findByMatricule(collaboratorMatricule).orElse(null);
        Company company = companyRepository.findByDenomination(companyDenomination);
        company.setStatus(Status.RESERVED);
        companyRepository.save(company);
        List<Collaborator> directors = collaboratorRepository.findByFonction(Fonction.GENERAL_DIRECTOR);
        String subject = "Entreprise réservée";
        String body = "Monsieur/Madame " + collaborator.getLastName() + " " + collaborator.getFirstName() +
                " a réservé l'entreprise " + company.getDenomination() + ".";
        for (Collaborator director : directors) {
            mailService.sendMail(director.getEmail(), subject, body);
        }
    }

}
