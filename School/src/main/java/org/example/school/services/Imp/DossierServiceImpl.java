package org.example.school.services.Imp;

import lombok.RequiredArgsConstructor;
import org.example.school.entities.Dossier;
import org.example.school.entities.Eleve;
import org.example.school.repositories.DossierRepository;
import org.example.school.repositories.EleveRepository;
import org.example.school.services.DossierService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service

@Transactional
public class DossierServiceImpl implements DossierService {

    private final DossierRepository dossierRepository;
    private final EleveRepository eleveRepository;

    public DossierServiceImpl(DossierRepository dossierRepository, EleveRepository eleveRepository) {
        this.dossierRepository = dossierRepository;
        this.eleveRepository = eleveRepository;
    }

    @Override
    public Dossier createDossier(Dossier dossier) {

        if (dossier.getDateCreation() == null) {
            dossier.setDateCreation(LocalDate.now());
        }


        if (dossier.getEleve() != null && dossier.getEleve().getEleve_id() != null) {
            Long eleveId = dossier.getEleve().getEleve_id();
            Eleve eleve = eleveRepository.findById(eleveId)
                    .orElseThrow(() -> new IllegalArgumentException("Élève introuvable: " + eleveId));
            dossier.setEleve(eleve);
        }

        return dossierRepository.save(dossier);
    }

    @Override
    public Dossier updateDossier(Long dossierId, Dossier dossierData) {
        Dossier dossier = dossierRepository.findById(dossierId)
                .orElseThrow(() -> new IllegalArgumentException("Dossier introuvable: " + dossierId));

        if (dossierData.getDateCreation() != null) {
            dossier.setDateCreation(dossierData.getDateCreation());
        }

        return dossierRepository.save(dossier);
    }

    @Override
    public void deleteDossier(Long dossierId) {
        if (!dossierRepository.existsById(dossierId)) {
            throw new IllegalArgumentException("Dossier introuvable: " + dossierId);
        }
        dossierRepository.deleteById(dossierId);
    }

    @Override
    @Transactional(readOnly = true)
    public Dossier getDossier(Long dossierId) {
        return dossierRepository.findById(dossierId)
                .orElseThrow(() -> new IllegalArgumentException("Dossier introuvable: " + dossierId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Dossier> listDossiers() {
        return dossierRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Dossier getDossierByNumero(String numeroInscription) {
        return dossierRepository.findByNumeroInscription(numeroInscription)
                .orElseThrow(() -> new IllegalArgumentException("Dossier introuvable (numéro): " + numeroInscription));
    }

    @Override
    @Transactional(readOnly = true)
    public Dossier getDossierByEleveId(Long eleveId) {
        return dossierRepository.findByEleveId(eleveId)
                .orElseThrow(() -> new IllegalArgumentException("Aucun dossier pour l'élève: " + eleveId));
    }
}
