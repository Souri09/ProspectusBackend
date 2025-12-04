package com.sesame.prospection.services;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.Company;
import com.sesame.prospection.entities.TypeVisit;
import com.sesame.prospection.entities.Visit;
import com.sesame.prospection.repository.ICollaboratorRepository;
import com.sesame.prospection.repository.ICompanyRepository;
import com.sesame.prospection.repository.IVisitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class VisitServiceImpl implements IVisitService{
    @Autowired
    IVisitRepository visitRepository;
    @Autowired
    ICollaboratorRepository collaboratorRepository;
    @Autowired
    ICompanyRepository companyRepository;
    @Override
    public List<Visit> getVisits() {
        return visitRepository.findAll();
    }

    @Override
    public List<Visit> getVisitsByCollaborator(String matricule) {
        return visitRepository.findByCollaboratorMatricule(matricule);
    }
    @Override
    public Visit addVisit(String matricule, String denomination, Date date, TypeVisit typeVisit) {
        Collaborator collaborator = collaboratorRepository.findByMatricule(matricule).orElse(null);
        Company company = companyRepository.findByDenomination(denomination);
        Visit visit = new Visit();
        visit.setDate(date);
        visit.setTypeVisit(typeVisit);
        visit.setCollaborator(collaborator);
        visit.setCompanies(List.of(company));
        return visitRepository.save(visit);
    }
}
