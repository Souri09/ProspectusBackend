package com.sesame.prospection.repository;

import com.sesame.prospection.entities.Collaborator;
import com.sesame.prospection.entities.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IContactRepository extends JpaRepository<Contact, Long> {

}
