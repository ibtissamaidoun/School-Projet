package org.example.school.repositories;

import org.example.school.entities.Dossier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface  DossierRepository extends JpaRepository<Dossier, Long> {
    Optional<Dossier> findByNumeroInscription(String numeroInscription);
    @Query("select d from Dossier d where d.eleve.eleve_id = :id")
    Optional<Dossier> findByEleveId(@Param("id") Long id);
}
