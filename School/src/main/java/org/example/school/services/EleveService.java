package org.example.school.services;


import org.example.school.entities.Eleve;
import org.springframework.stereotype.Service;

import java.util.List;


public interface EleveService {
    Eleve createEleve(Eleve eleve, Long filiereId, List<Long> coursIds);


    Eleve updateEleve(Long eleveId, Eleve eleveData, Long filiereId, List<Long> coursIds);

    void deleteEleve(Long eleveId);

    Eleve getEleve(Long eleveId);

    List<Eleve> listEleves();


}
