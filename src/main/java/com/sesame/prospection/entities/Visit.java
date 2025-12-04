package com.sesame.prospection.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Visit implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date date;
    @Enumerated(EnumType.STRING)
    TypeVisit typeVisit;
    @ManyToOne
    Collaborator collaborator;
    @ManyToMany
    List<Company> companies;

    public void setCompanies(List<Company> companies) {
        this.companies = companies;
    }
    public void setCollaborator(Collaborator collaborator) {
        this.collaborator = collaborator;
    }

    public void setDate(Date date) {
        this.date = date;
    }
    public void setTypeVisit(TypeVisit typeVisit) {
        this.typeVisit = typeVisit;
    }
}
