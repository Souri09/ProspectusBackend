package com.sesame.prospection.controller;

import com.sesame.prospection.entities.TypeVisit;
import com.sesame.prospection.entities.Visit;
import com.sesame.prospection.services.IVisitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class VisitController {
    @Autowired
    IVisitService visitService;


    @PostMapping("/addVisit")
    public Visit addVisit(
            @RequestParam String matricule,
            @RequestParam String denomination,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date date,
            @RequestParam TypeVisit typeVisit
    ) {
        return visitService.addVisit(matricule, denomination, date, typeVisit);
    }
    @GetMapping("/getVisitsByCollab")
    public List<Visit> getVisitsByCollab(@RequestParam String matricule) {
        return visitService.getVisitsByCollaborator(matricule);
    }
    @GetMapping("/getAllVisits")
    public List<Visit> getAllVisits() {
        return visitService.getVisits();
    }

}
