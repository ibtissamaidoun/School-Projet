package org.example.school.services;

import org.example.school.entities.Dossier;

import java.util.List;

public interface DossierService {

    Dossier createDossier(Dossier dossier);

    Dossier updateDossier(Long dossierId, Dossier dossierData);

    void deleteDossier(Long dossierId);

    Dossier getDossier(Long dossierId);

    List<Dossier> listDossiers();

    Dossier getDossierByNumero(String numeroInscription);

    Dossier getDossierByEleveId(Long eleveId);
}
