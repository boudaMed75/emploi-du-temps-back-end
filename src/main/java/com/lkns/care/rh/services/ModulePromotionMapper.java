package com.lkns.care.rh.services;

import com.lkns.care.rh.dao.ModuleRepository; // Assuming ModuleRepository exists in DAO
import com.lkns.care.rh.dao.SemestreRepository; // Assuming SemestreRepository exists in DAO
import com.lkns.care.rh.dao.EnseignantRepository; // Assuming EnseignantRepository exists in DAO
import com.lkns.care.rh.dao.PromotionRepository; // Assuming PromotionRepository exists in DAO
import com.lkns.care.rh.dto.modulepromotion.ModulePromotionDto;
import com.lkns.care.rh.dto.modulepromotion.ModulePromotionRequest;
import com.lkns.care.rh.models.ModulePromotion;
import com.lkns.care.rh.models.Module; // Import for Module entity
import com.lkns.care.rh.models.Semestre; // Import for Semestre entity
import com.lkns.care.rh.models.Enseignant; // Import for Enseignant entity
import com.lkns.care.rh.models.Promotion; // Import for Promotion entity
import com.lkns.care.rh.exception.ResourceNotFoundException; // Ensure this class exists
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ModulePromotionMapper {

    private final ModuleRepository moduleRepository;
    private final SemestreRepository semestreRepository;
    private final EnseignantRepository enseignantRepository;
    private final PromotionRepository promotionRepository;

    public ModulePromotionDto toDto(ModulePromotion modulepromotion) {
        return ModulePromotionDto.builder()
                .id(modulepromotion.getId())
                .code(modulepromotion.getCode())
                .moduleReferenceId(modulepromotion.getModuleReference() != null ? modulepromotion.getModuleReference().getId() : null)
                .moduleReferenceNom(modulepromotion.getModuleReference() != null ? modulepromotion.getModuleReference().getLibelle() : null)
                .semestreId(modulepromotion.getSemestre() != null ? modulepromotion.getSemestre().getId() : null)
                .semestreNom(modulepromotion.getSemestre() != null ? modulepromotion.getSemestre().getAnneeUniv() : null)
                .enseignantResponsableId(modulepromotion.getEnseignantResponsable() != null ? modulepromotion.getEnseignantResponsable().getId() : null)
                .enseignantResponsableNomComplet(modulepromotion.getEnseignantResponsable() != null ? modulepromotion.getEnseignantResponsable().getPrenom() + " " + modulepromotion.getEnseignantResponsable().getNom() : null)
                .promotionId(modulepromotion.getPromotion() != null ? modulepromotion.getPromotion().getId() : null)
                .promotionCode(modulepromotion.getPromotion() != null ? modulepromotion.getPromotion().getCodePromotion() : null)
                .build();
    }

    public ModulePromotion requestToEntity(ModulePromotionRequest request) {
        ModulePromotion modulepromotion = new ModulePromotion();
        modulepromotion.setCode(request.getCode());
        
        // Fetch and set associated Module
        if (request.getModuleReferenceId() != null) {
            Module module = moduleRepository.findById(request.getModuleReferenceId())
                .orElseThrow(() -> new ResourceNotFoundException("Module non trouvé avec l'ID: " + request.getModuleReferenceId()));
            modulepromotion.setModuleReference(module);
        } else {
            throw new IllegalArgumentException("L'ID du module de référence est obligatoire.");
        }
        
        // Fetch and set associated Semestre
        if (request.getSemestreId() != null) {
            Semestre semestre = semestreRepository.findById(request.getSemestreId())
                .orElseThrow(() -> new ResourceNotFoundException("Semestre non trouvé avec l'ID: " + request.getSemestreId()));
            modulepromotion.setSemestre(semestre);
        } else {
            throw new IllegalArgumentException("L'ID du semestre est obligatoire.");
        }
        
        // Fetch and set associated EnseignantResponsable
        if (request.getEnseignantResponsableId() != null) {
            Enseignant enseignant = enseignantRepository.findById(request.getEnseignantResponsableId())
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant responsable non trouvé avec l'ID: " + request.getEnseignantResponsableId()));
            modulepromotion.setEnseignantResponsable(enseignant);
        } else {
            // This field might be optional, adjust accordingly if not mandatory
            modulepromotion.setEnseignantResponsable(null);
        }

        // Fetch and set associated Promotion
        if (request.getPromotionId() != null) {
            Promotion promotion = promotionRepository.findById(request.getPromotionId())
                .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée avec l'ID: " + request.getPromotionId()));
            modulepromotion.setPromotion(promotion);
        } else {
            throw new IllegalArgumentException("L'ID de la promotion est obligatoire.");
        }
        
        return modulepromotion;
    }

    public void updateEntityFromRequest(ModulePromotion existingModulePromotion, ModulePromotionRequest request) {
        existingModulePromotion.setCode(request.getCode());
        
        // Update associated Module
        if (request.getModuleReferenceId() != null) {
            Module module = moduleRepository.findById(request.getModuleReferenceId())
                .orElseThrow(() -> new ResourceNotFoundException("Module non trouvé avec l'ID: " + request.getModuleReferenceId()));
            existingModulePromotion.setModuleReference(module);
        } else {
            throw new IllegalArgumentException("L'ID du module de référence est obligatoire pour la mise à jour.");
        }
        
        // Update associated Semestre
        if (request.getSemestreId() != null) {
            Semestre semestre = semestreRepository.findById(request.getSemestreId())
                .orElseThrow(() -> new ResourceNotFoundException("Semestre non trouvé avec l'ID: " + request.getSemestreId()));
            existingModulePromotion.setSemestre(semestre);
        } else {
            throw new IllegalArgumentException("L'ID du semestre est obligatoire pour la mise à jour.");
        }

        // Update associated EnseignantResponsable
        if (request.getEnseignantResponsableId() != null) {
            Enseignant enseignant = enseignantRepository.findById(request.getEnseignantResponsableId())
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant responsable non trouvé avec l'ID: " + request.getEnseignantResponsableId()));
            existingModulePromotion.setEnseignantResponsable(enseignant);
        } else {
            existingModulePromotion.setEnseignantResponsable(null); // Allow clearing if no ID is provided
        }

        // Update associated Promotion
        if (request.getPromotionId() != null) {
            Promotion promotion = promotionRepository.findById(request.getPromotionId())
                .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée avec l'ID: " + request.getPromotionId()));
            existingModulePromotion.setPromotion(promotion);
        } else {
            throw new IllegalArgumentException("L'ID de la promotion est obligatoire pour la mise à jour.");
        }
    }
}
