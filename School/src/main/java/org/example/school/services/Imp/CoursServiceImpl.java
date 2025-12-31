package org.example.school.services.Imp;

import lombok.RequiredArgsConstructor;
import org.example.school.entities.Cours;
import org.example.school.entities.Filiere;
import org.example.school.repositories.CoursRepository;
import org.example.school.repositories.FiliereRepository;
import org.example.school.services.CoursService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service

@Transactional
public class CoursServiceImpl implements CoursService {

    private final CoursRepository coursRepository;
    private final FiliereRepository filiereRepository;

    public CoursServiceImpl(CoursRepository coursRepository, FiliereRepository filiereRepository) {
        this.coursRepository = coursRepository;
        this.filiereRepository = filiereRepository;
    }

    @Override
    public Cours createCours(Cours cours, List<Long> filiereIds) {

        // Optionnel : vérifier unicité du code si tu as existsByCode


        // Associer les filières si fournies
        if (filiereIds != null && !filiereIds.isEmpty()) {
            Set<Filiere> filieres = new HashSet<>(filiereRepository.findAllById(filiereIds));
            if (filieres.size() != filiereIds.size()) {
                throw new IllegalArgumentException("Une ou plusieurs filières introuvables.");
            }

            // Mettre à jour les deux côtés (recommandé)
            for (Filiere f : filieres) {
                cours.getFilieres().add(f);
                f.getCours().add(cours);
            }
        }

        return coursRepository.save(cours);
    }

    @Override
    public Cours updateCours(Long coursId, Cours coursData, List<Long> filiereIds) {

        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new IllegalArgumentException("Cours introuvable: " + coursId));

        // Champs simples
        cours.setCode(coursData.getCode());
        cours.setIntutule(coursData.getIntutule());

        // Remplacer la liste des filières si filiereIds fourni
        if (filiereIds != null) {

            // 1) casser anciens liens des 2 côtés
            for (Filiere oldF : new HashSet<>(cours.getFilieres())) {
                oldF.getCours().remove(cours);
            }
            cours.getFilieres().clear();

            // 2) ajouter nouveaux liens
            if (!filiereIds.isEmpty()) {
                Set<Filiere> newFilieres = new HashSet<>(filiereRepository.findAllById(filiereIds));
                if (newFilieres.size() != filiereIds.size()) {
                    throw new IllegalArgumentException("Une ou plusieurs filières introuvables.");
                }

                for (Filiere f : newFilieres) {
                    cours.getFilieres().add(f);
                    f.getCours().add(cours);
                }
            }
        }

        return coursRepository.save(cours);
    }

    @Override
    public void deleteCours(Long coursId) {
        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new IllegalArgumentException("Cours introuvable: " + coursId));

        // Casser liens ManyToMany avec filières (bonne pratique)
        for (Filiere f : new HashSet<>(cours.getFilieres())) {
            f.getCours().remove(cours);
        }
        cours.getFilieres().clear();

        // Casser liens ManyToMany avec élèves (si tu as cours.getEleves())
        // (utile si tu as la relation Eleve<->Cours bidirectionnelle)
        if (cours.getEleves() != null) {
            cours.getEleves().forEach(e -> e.getCours().remove(cours));
            cours.getEleves().clear();
        }

        coursRepository.delete(cours);
    }

    @Override
    @Transactional(readOnly = true)
    public Cours getCours(Long coursId) {
        return coursRepository.findById(coursId)
                .orElseThrow(() -> new IllegalArgumentException("Cours introuvable: " + coursId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Cours> listCours() {
        return coursRepository.findAll();
    }

    @Override
    public Cours addFiliereToCours(Long coursId, Long filiereId) {

        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new IllegalArgumentException("Cours introuvable: " + coursId));

        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new IllegalArgumentException("Filière introuvable: " + filiereId));

        cours.getFilieres().add(filiere);
        filiere.getCours().add(cours);

        return coursRepository.save(cours);
    }

    @Override
    public Cours removeFiliereFromCours(Long coursId, Long filiereId) {

        Cours cours = coursRepository.findById(coursId)
                .orElseThrow(() -> new IllegalArgumentException("Cours introuvable: " + coursId));

        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new IllegalArgumentException("Filière introuvable: " + filiereId));

        cours.getFilieres().remove(filiere);
        filiere.getCours().remove(cours);

        return coursRepository.save(cours);
    }
}
