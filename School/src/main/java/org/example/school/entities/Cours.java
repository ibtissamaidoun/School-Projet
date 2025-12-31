package org.example.school.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;


@Entity

@Table(name = "cours")
public class Cours {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cours_id")
    private Long cours_id;

    private String code;
    private String intutule;
    @ManyToMany(mappedBy = "cours")
    private Set<Filiere> filieres = new HashSet<>();


    @ManyToMany(mappedBy = "cours")
    private Set<Eleve> eleves = new HashSet<>();


    public Long getCours_id() {
        return cours_id;
    }

    public void setCours_id(Long cours_id) {
        this.cours_id = cours_id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getIntutule() {
        return intutule;
    }

    public void setIntutule(String intutule) {
        this.intutule = intutule;
    }

    public Set<Filiere> getFilieres() {
        return filieres;
    }

    public void setFilieres(Set<Filiere> filieres) {
        this.filieres = filieres;
    }

    public Set<Eleve> getEleves() {
        return eleves;
    }

    public void setEleves(Set<Eleve> eleves) {
        this.eleves = eleves;
    }
}

