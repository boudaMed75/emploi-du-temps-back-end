package com.lkns.care.rh.services.semestreServices;

import com.lkns.care.rh.dto.semestre.SemestreDto;
import com.lkns.care.rh.dto.semestre.SemestreRequest;

import java.time.LocalDate;
import java.util.List;

public interface SemestreService {
    SemestreDto createSemestre(SemestreRequest request);
    SemestreDto updateSemestre(Long id, SemestreRequest request);
    void deleteSemestre(Long id);
    List<SemestreDto> getAllSemestres();
    SemestreDto getSemestreById(Long id);
    List<SemestreDto> getSemestresByAnneeUniversitaire(Long anneeUniversitaireId);
    void generateAutomaticSemestresForAnnee(Long anneeUniversitaireId, LocalDate startDate);
}
