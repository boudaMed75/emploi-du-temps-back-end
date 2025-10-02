package com.lkns.care.rh.repository;

import com.lkns.care.rh.models.AnneeUniversitaire;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AnneeUniversitaireRepository extends JpaRepository<AnneeUniversitaire, Long> {
    Optional<AnneeUniversitaire> findByAnnee(String annee);
}
