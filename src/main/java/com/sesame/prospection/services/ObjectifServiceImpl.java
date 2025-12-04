package com.sesame.prospection.services;

import com.sesame.prospection.entities.Objectif;
import com.sesame.prospection.repository.IObjectifRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ObjectifServiceImpl implements IObjetifService{
    @Autowired
    IObjectifRepository objectifRepository;

    @Override
    public Objectif addObjectif(Objectif objetif) {
        return objectifRepository.save(objetif);
    }

    @Override
    public Objectif updateObjectif(Objectif objetif) {
        return objectifRepository.save(objetif);
    }

    @Override
    public void deleteObjectif(Objectif objetif) {
         objectifRepository.delete(objetif);
    }

    @Override
    public List<Objectif> getAllObjectif() {
        return objectifRepository.findAll();
    }
}
