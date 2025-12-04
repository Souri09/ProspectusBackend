package com.sesame.prospection.services;

import com.sesame.prospection.entities.TypeVisit;
import com.sesame.prospection.entities.Visit;

import java.util.Date;
import java.util.List;

public interface IVisitService {
    public List<Visit> getVisits();
    public List<Visit> getVisitsByCollaborator(String matricule);
    public Visit addVisit(String matricule, String denomination, Date date, TypeVisit typeVisit);

    }
