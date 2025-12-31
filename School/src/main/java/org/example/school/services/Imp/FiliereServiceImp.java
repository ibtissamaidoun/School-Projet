package org.example.school.services.Imp;

import org.example.school.entities.Cours;
import org.example.school.entities.Filiere;
import org.example.school.repositories.CoursRepository;
import org.example.school.repositories.FiliereRepository;
import org.example.school.services.FiliereService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FiliereServiceImp implements FiliereService {
    private FiliereRepository filiereRepository;
    private CoursRepository coursRepository;

    public FiliereServiceImp(FiliereRepository filiereRepository, CoursRepository coursRepository) {
        this.filiereRepository = filiereRepository;
        this.coursRepository = coursRepository;
    }
    @Override
    public Filiere CreateFiliere(Filiere filiere) {
        if (filiereRepository.existsByCode(filiere.getCode())) {
            throw new IllegalArgumentException("Filiere already exists");
        }

        return filiereRepository.save(filiere);
    }

    @Override
    public List<Filiere> GetFilieres() {
        return filiereRepository.findAll();
    }

    @Override
    public Filiere GetFiliereById(Long id) {
        return filiereRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Filiere not found"));
    }

    @Override
    public Filiere updateFiliere(Long filiereId, Filiere filiereData) {

        Filiere filiere = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new IllegalArgumentException("Filiere introuvable: " + filiereId));

        filiere.setName(filiereData.getName());
        filiere.setCode(filiereData.getCode()); // si tu autorises la modification du code

        return filiereRepository.save(filiere);
    }

    @Override

    public void deleteFiliere(Long filiereId) {
        Filiere f = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new IllegalArgumentException("Filière introuvable: " + filiereId));
        if (f.getEleves() != null && !f.getEleves().isEmpty()) {
            throw new IllegalStateException("Impossible de supprimer: filière contient des élèves.");
        }

        if (f.getCours() != null) {
            f.getCours().forEach(c -> c.getFilieres().remove(f));
            f.getCours().clear();
        }

        filiereRepository.delete(f);

    }


    @Override
    public Filiere addCoursToFiliere(Long filiereId, Long coursId) {
        Filiere f = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new IllegalArgumentException("Filière introuvable: " + filiereId));

        Cours c = coursRepository.findById(coursId)
                .orElseThrow(() -> new IllegalArgumentException("Cours introuvable: " + coursId));
        f.getCours().add(c);
        c.getFilieres().add(f);

        return filiereRepository.save(f);
    }
    @Override
    public Filiere removeCoursFromFiliere(Long filiereId, Long coursId) {
        Filiere f = filiereRepository.findById(filiereId)
                .orElseThrow(() -> new IllegalArgumentException("Filière introuvable: " + filiereId));

        Cours c = coursRepository.findById(coursId)
                .orElseThrow(() -> new IllegalArgumentException("Cours introuvable: " + coursId));

        f.getCours().remove(c);
        c.getFilieres().remove(f);

        return filiereRepository.save(f);
    }
}
