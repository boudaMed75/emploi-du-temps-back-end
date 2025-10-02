package com.lkns.care.rh.services;

import com.lkns.care.rh.dto.modulepromotion.ModulePromotionDto;
import com.lkns.care.rh.dto.modulepromotion.ModulePromotionRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ModulePromotionService {
    // Basic CRUD Operations
    ModulePromotionDto createModulePromotion(ModulePromotionRequest request);
    ModulePromotionDto getModulePromotionById(Long id);
    Page<ModulePromotionDto> getAllModulePromotions(Pageable pageable);
    ModulePromotionDto updateModulePromotion(Long id, ModulePromotionRequest request);
    void deleteModulePromotion(Long id);

    // Custom query methods
    List<ModulePromotionDto> getModulePromotionsByPromotionId(Long promotionId);
    List<ModulePromotionDto> getModulePromotionsBySemestreId(Long semestreId);
    List<ModulePromotionDto> getModulePromotionsByEnseignantResponsableId(Long enseignantId);
}
