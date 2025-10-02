package com.lkns.care.rh.services.anneeUniversitaireServices;

import com.lkns.care.rh.dto.anneeuniversitaire.AnneeUniversitaireDto;
import com.lkns.care.rh.dto.anneeuniversitaire.AnneeUniversitaireRequest;

import java.util.List;

public interface AnneeUniversitaireService {
    AnneeUniversitaireDto createAnneeUniversitaire(AnneeUniversitaireRequest request);
    AnneeUniversitaireDto updateAnneeUniversitaire(Long id, AnneeUniversitaireRequest request);
    void deleteAnneeUniversitaire(Long id);
    List<AnneeUniversitaireDto> getAllAnneeUniversitaires();
    AnneeUniversitaireDto getAnneeUniversitaireById(Long id);
    AnneeUniversitaireDto getAnneeUniversitaireByAnnee(String annee);
}
