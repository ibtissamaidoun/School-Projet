package org.example.school.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class Dossier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String numeroInscription;
    private LocalDate dateCreation;

    @OneToOne
    @JoinColumn(name = "eleve_id", unique = true, nullable = false)
    private Eleve eleve;

    public void setId(Long id) {
        this.id = id;
    }

    public void setNumeroInscription(String numeroInscription) {
        this.numeroInscription = numeroInscription;
    }

    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public void setEleve(Eleve eleve) {
        this.eleve = eleve;
    }

    public Long getId() {
        return id;
    }

    public String getNumeroInscription() {
        return numeroInscription;
    }

    public LocalDate getDateCreation() {
        return dateCreation;
    }

    public Eleve getEleve() {
        return eleve;
    }
}
