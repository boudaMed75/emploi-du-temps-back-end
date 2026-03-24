package com.lkns.care.rh.dao;


import org.springframework.data.jpa.repository.JpaRepository;

import com.lkns.care.rh.models.Semestre;
import com.lkns.care.rh.models.enums.NumeroSemester;

import java.util.List;
import java.util.Optional;

public interface SemestreRepository extends JpaRepository<Semestre, Long> {
    List<Semestre> findSemestreByNum(NumeroSemester numeroSemester);
    List<Semestre> findByAnneeUniversitaireId(Long anneeUniversitaireId);
    Optional<Semestre> findByNum(NumeroSemester num);
}
