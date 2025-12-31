package org.example.school.services.Imp;

import org.example.school.entities.Cours;
import org.example.school.entities.Dossier;
import org.example.school.entities.Eleve;
import org.example.school.entities.Filiere;
import org.example.school.repositories.CoursRepository;
import org.example.school.repositories.DossierRepository;
import org.example.school.repositories.EleveRepository;
import org.example.school.repositories.FiliereRepository;
import org.example.school.services.EleveService;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service

@Transactional
public class EleveServiceImpl implements EleveService {

    private final EleveRepository eleveRepository;
    private final FiliereRepository filiereRepository;
    private final CoursRepository coursRepository;
    private final DossierRepository dossierRepository;

    public EleveServiceImpl(EleveRepository eleveRepository, FiliereRepository filiereRepository, CoursRepository coursRepository, DossierRepository dossierRepository) {
        this.eleveRepository = eleveRepository;
        this.filiereRepository = filiereRepository;
        this.coursRepository = coursRepository;
        this.dossierRepository = dossierRepository;
    }
    @Override
    public Eleve createEleve(Eleve eleve, Long filiereId, List<Long> coursIds) {

        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new IllegalArgumentException("Filière introuvable: " + filiereId));
        eleve.setFiliere(filiere);

        if (coursIds != null && !coursIds.isEmpty()) {
            Set<Cours> coursSet = new HashSet<>(coursRepository.findAllById(coursIds));

            if (coursSet.size() != coursIds.size()) {
                throw new IllegalArgumentException("Un ou plusieurs cours introuvables.");
            }
            coursSet.forEach(eleve::addCours);
        }

        // 1️⃣ Créer le dossier
        Dossier dossier = new Dossier();
        dossier.setDateCreation(LocalDate.now());

        // 2️⃣ Lier LES DEUX CÔTÉS (OBLIGATOIRE)
        dossier.setEleve(eleve);
        eleve.setDossierAdministratif(dossier);

        // 3️⃣ Sauvegarder UNE SEULE FOIS (cascade)
        Eleve savedEleve = eleveRepository.save(eleve);

        // 4️⃣ Maintenant seulement, générer le numéro
        int annee = LocalDate.now().getYear();
        String codeFiliere = savedEleve.getFiliere() != null
                ? savedEleve.getFiliere().getCode()
                : "NA";

        dossier.setNumeroInscription(
                codeFiliere + "-" + annee + "-" + savedEleve.getEleve_id()
        );

        return savedEleve;
    }


    @Override
    public Eleve updateEleve(Long eleveId, Eleve eleveData, Long filiereId, List<Long> coursIds) {

        Eleve eleve = eleveRepository.findById(eleveId)
                .orElseThrow(() -> new IllegalArgumentException("Élève introuvable: " + eleveId));

        eleve.setNom(eleveData.getNom());
        eleve.setPrenom(eleveData.getPrenom());
        if (filiereId != null) {
            Filiere filiere = filiereRepository.findById(filiereId)
                    .orElseThrow(() -> new IllegalArgumentException("Filière introuvable: " + filiereId));
            eleve.setFiliere(filiere);
        }

        if (coursIds != null) {
            new HashSet<>(eleve.getCours()).forEach(eleve::removeCours);

            if (!coursIds.isEmpty()) {
                Set<Cours> coursSet = new HashSet<>(coursRepository.findAllById(coursIds));
                if (coursSet.size() != coursIds.size()) {
                    throw new IllegalArgumentException("Un ou plusieurs cours introuvables.");
                }
                coursSet.forEach(eleve::addCours);
            }
        }


        return eleveRepository.save(eleve);
    }

    @Override
    public void deleteEleve(Long eleveId) {
        if (!eleveRepository.existsById(eleveId)) {
            throw new IllegalArgumentException("Élève introuvable: " + eleveId);
        }
        // orphanRemoval=true sur dossier => supprimé automatiquement
        eleveRepository.deleteById(eleveId);
    }

    @Override
    @Transactional(readOnly = true)
    public Eleve getEleve(Long eleveId) {
        return eleveRepository.findById(eleveId)
                .orElseThrow(() -> new IllegalArgumentException("Élève introuvable: " + eleveId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Eleve> listEleves() {
        return eleveRepository.findAll();
    }
}
