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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Collaborator implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String abbreviation;
    private String email;
    private String password;
    private Fonction fonction;
    private String matricule;
    private Date integrationdate;
    private Date outdate;
    @Enumerated(EnumType.STRING)
    private Role role;
    @ElementCollection(targetClass = Branche.class)
    @Enumerated(EnumType.STRING)
    private List<Branche> branches = new ArrayList<>();
    @ElementCollection(targetClass = Regime.class)
    @Enumerated(EnumType.STRING)
    private List<Regime> regimes = new ArrayList<>();
    @ElementCollection(targetClass = Governorate.class)
    @Enumerated(EnumType.STRING)
    private List<Governorate> governorates = new ArrayList<>();

    /*@OneToMany(mappedBy = "collaborator")
    List<Company> companies = new ArrayList<>();*/
    @OneToMany(mappedBy = "collaborator")
    @JsonIgnore
    private List<CollaboratorCompany> affectations;
    @OneToMany
    List<Objectif> objectifs = new ArrayList<>();
    @ManyToOne
    Client client;
    @OneToMany(mappedBy = "collaborator")
    @JsonIgnore
    List<Visit> visits;



    public List<Objectif> getObjectifs() {
        return objectifs;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public Fonction getFonction() {
        return fonction;
    }

    public Client getClient() {
        return client;
    }

    public Long getId() {
        return id;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }


    public void setClient(Client client) {
        this.client = client;
    }

    public List<Branche> getBranches() {
        return branches;
    }
    public void setBranches(List<Branche> branches) {
        this.branches = branches;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public List<Regime> getRegimes() {
        return regimes;
    }
    public List<Governorate> getGovernorates() {
        return governorates;
    }
    public void setRegimes(List<Regime> regimes) {
        this.regimes = regimes;
    }
    public void setGovernorates(List<Governorate> governorates) {
        this.governorates = governorates;
    }
}
