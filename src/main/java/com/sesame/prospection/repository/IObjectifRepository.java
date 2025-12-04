package com.sesame.prospection.repository;

import com.sesame.prospection.entities.Objectif;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IObjectifRepository extends JpaRepository<Objectif, Long> {
}
