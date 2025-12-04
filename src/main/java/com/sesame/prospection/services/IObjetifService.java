package com.sesame.prospection.services;

import com.sesame.prospection.entities.Objectif;

import java.util.List;

public interface IObjetifService {
    public Objectif addObjectif(Objectif objetif);
    public Objectif updateObjectif(Objectif objetif);
    public void deleteObjectif(Objectif objetif);
    public List<Objectif> getAllObjectif();
}
