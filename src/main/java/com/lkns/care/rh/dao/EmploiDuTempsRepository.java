package com.lkns.care.rh.dao;

import com.lkns.care.rh.models.Classes;
import com.lkns.care.rh.models.EmploiDuTemps;
import com.lkns.care.rh.models.Semestre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmploiDuTempsRepository extends JpaRepository<EmploiDuTemps, Long> {
    Optional<EmploiDuTemps> findByClasseAndSemestre(Classes classe, Semestre semestre);
    List<EmploiDuTemps> findByClasseId(Long classeId);
}