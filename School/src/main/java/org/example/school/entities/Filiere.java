package org.example.school.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name = "filiere")
public class Filiere {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_filiere")
    private Long id;
    @Column(unique = true, nullable = false)
    private String name;
    @Column(unique = true, nullable = false)
    private String code;

    @ManyToMany
    @JoinTable(
            name = "filiere_cours",
            joinColumns = @JoinColumn(name = "id_filiere"),
            inverseJoinColumns = @JoinColumn(name = "cours_id")
    )
    Set<Cours> cours = new HashSet<>();

    @OneToMany(mappedBy = "filiere")
    private Set<Eleve> eleves = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId_filiere(Long id_filiere) {
        this.id = id_filiere;
    }


    public Set<Cours> getCours() {
        return cours;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public Set<Eleve> getEleves() {
        return eleves;
    }



    public void setEleves(Set<Eleve> eleves) {
        this.eleves = eleves;
    }

    public void setCours(Set<Cours> cours) {
        this.cours = cours;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }




}

