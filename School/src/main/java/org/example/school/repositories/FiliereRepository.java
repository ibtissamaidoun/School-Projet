package org.example.school.repositories;

import org.example.school.entities.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  FiliereRepository extends JpaRepository<Filiere,Long> {
    Boolean existsByCode(String code ) ;

}
