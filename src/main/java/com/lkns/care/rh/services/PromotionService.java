package com.lkns.care.rh.services;

import com.lkns.care.rh.dto.promotion.PromotionDto;
import com.lkns.care.rh.dto.promotion.PromotionRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PromotionService {
    PromotionDto createPromotion(PromotionRequest request);
    PromotionDto getPromotionById(Long id);
    Page<PromotionDto> getAllPromotions(Pageable pageable);
    PromotionDto updatePromotion(Long id, PromotionRequest request);
    void deletePromotion(Long id);

    // Specific methods for relations (e.g., filter by associated entities)
    List<PromotionDto> getPromotionsByFiliereId(Long filiereId);
    List<PromotionDto> getPromotionsByAnneeUniversitaireId(Long anneeId);
}
