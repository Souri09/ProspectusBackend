package com.sesame.prospection.controller;

import com.sesame.prospection.entities.Objectif;
import com.sesame.prospection.services.IObjetifService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
@CrossOrigin(origins = "*", allowedHeaders = "*")

public class ObjectifController {
    @Autowired
    IObjetifService objetifService;

    @PostMapping("/addObjectif")
    public Objectif addObjectif(@RequestBody Objectif objetif) {
        return objetifService.addObjectif(objetif);
    }
    @GetMapping("/getAllObjectives")
    public List<Objectif> getAllObjectifs() {
        return objetifService.getAllObjectif();
    }
    @PutMapping("/updateObjective")
    public Objectif updateObjective(@RequestBody Objectif objetif) {
        return objetifService.updateObjectif(objetif);
    }
    @DeleteMapping("/deleteObjective")
    public void deleteObjective(@RequestBody Objectif objetif) {
        objetifService.deleteObjectif(objetif);
    }
}
