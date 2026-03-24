package com.lkns.care.rh.dao;

import com.lkns.care.rh.models.Seance;
import com.lkns.care.rh.models.Salles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;

@Repository
public interface SeanceRepository extends JpaRepository<Seance, Long> {

    
    List<Seance> findByJourAndSalleAndHeureDebutBeforeAndHeureFinAfter(
            String jour, Salles salle, LocalTime heureFin, LocalTime heureDebut);


    List<Seance> findByEmploiDuTempsId(Long emploiDuTempsId);
}