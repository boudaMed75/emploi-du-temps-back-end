package com.lkns.care.rh.services;

import com.lkns.care.rh.dto.inscription.InscriptionDto;
import com.lkns.care.rh.dto.inscription.InscriptionRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface InscriptionService {
    // Basic CRUD Operations
    InscriptionDto createInscription(InscriptionRequest request);
    InscriptionDto getInscriptionById(Long id);
    Page<InscriptionDto> getAllInscriptions(Pageable pageable);
    InscriptionDto updateInscription(Long id, InscriptionRequest request);
    void deleteInscription(Long id);

    // Specific Inscription methods
    InscriptionDto inscriptionAutomatique(Long etudiantId, Long promotionId);
    InscriptionDto etudiantFaitInscription(Long etudiantId, Long promotionId, boolean redoublant, int annee);
    List<InscriptionDto> getInscriptionsByPromotion(Long promotionId);
}
