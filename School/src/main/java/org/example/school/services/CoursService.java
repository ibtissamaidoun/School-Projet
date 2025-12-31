package org.example.school.services;

import org.example.school.entities.Cours;

import java.util.List;

public interface CoursService {

    Cours createCours(Cours cours, List<Long> filiereIds);

    Cours updateCours(Long coursId, Cours coursData, List<Long> filiereIds);

    void deleteCours(Long coursId);

    Cours getCours(Long coursId);

    List<Cours> listCours();


    Cours addFiliereToCours(Long coursId, Long filiereId);

    Cours removeFiliereFromCours(Long coursId, Long filiereId);
}
