package org.example.school.services;

import org.example.school.entities.Cours;
import org.example.school.entities.Filiere;

import java.util.List;

public interface FiliereService {
    Filiere CreateFiliere(Filiere filiere);
    List<Filiere> GetFilieres();
    Filiere GetFiliereById(Long  id);
    Filiere updateFiliere(Long filiereId, Filiere filiereData);
    void deleteFiliere(Long filiereId);
    Filiere addCoursToFiliere(Long filiereId, Long coursId);
    Filiere removeCoursFromFiliere(Long filiereId, Long coursId);

}
