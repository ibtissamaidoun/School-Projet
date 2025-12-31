package org.example.school.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "eleves")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Eleve {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eleve_id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;


    @ManyToOne
    @JoinColumn(name = "id_filiere")
    private Filiere filiere;

    public Long getEleve_id() {
        return eleve_id;
    }

    public void setEleve_id(Long eleve_id) {
        this.eleve_id = eleve_id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Filiere getFiliere() {
        return filiere;
    }

    public void setFiliere(Filiere filiere) {
        this.filiere = filiere;
    }

    public Set<Cours> getCours() {
        return cours;
    }

    public void setCours(Set<Cours> cours) {
        this.cours = cours;
    }

    public Dossier getDossierAdministratif() {
        return dossierAdministratif;
    }

    public void setDossierAdministratif(Dossier dossierAdministratif) {
        this.dossierAdministratif = dossierAdministratif;
    }

    @ManyToMany
    @JoinTable(
            name = "eleve_cours",
            joinColumns = @JoinColumn(name = "eleve_id"),
            inverseJoinColumns = @JoinColumn(name = "cours_id")
    )
    private Set<Cours> cours = new HashSet<>();


    @OneToOne(mappedBy = "eleve", cascade = CascadeType.ALL, orphanRemoval = true)
    private Dossier dossierAdministratif;

    public void addCours(Cours cours) {
        this.cours.add(cours);
        if(!cours.getEleves().contains(this)) {
            cours.getEleves().add(this);
        }

    }

    public void removeCours(Cours c) {
        this.cours.remove(c);
        c.getEleves().remove(this);
    }
//    public void setDossierAdministratif(Dossier dossier) {
//        this.dossierAdministratif = dossier;
//        if (dossier != null) dossier.setEleve(this);
//    }
}
