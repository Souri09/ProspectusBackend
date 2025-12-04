package com.sesame.prospection.repository;

import com.sesame.prospection.entities.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ICompanyRepository extends JpaRepository<Company, Long> {
    public List<Company> findAllByDenominationIn(List<String> denomination);
    public Company findByDenomination(String denomination);
}
