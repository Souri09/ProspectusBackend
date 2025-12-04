package com.sesame.prospection.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CollaboratorCompany implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne
    private Company company;

    @ManyToOne
    private Collaborator collaborator;

    private LocalDate dateAffectation;

    public void setCollaborator(Collaborator collaborator) {
        this.collaborator = collaborator;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public void setDateAffectation(LocalDate dateAffectation) {
        this.dateAffectation = dateAffectation;
    }

    public Company getCompany() {
        return company;
    }

    public Collaborator getCollaborator() {
        return collaborator;
    }
}
