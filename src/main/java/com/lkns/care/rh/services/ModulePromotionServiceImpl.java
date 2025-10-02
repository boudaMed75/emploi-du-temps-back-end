package com.lkns.care.rh.services;

import com.lkns.care.rh.dao.*;
import com.lkns.care.rh.dto.modulepromotion.ModulePromotionDto;

import com.lkns.care.rh.exception.ResourceNotFoundException;
import com.lkns.care.rh.models.*;
import com.lkns.care.rh.models.Module;
import com.lkns.care.rh.models.enums.NumeroSemester;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ModulePromotionServiceImpl  {

    private final PromotionRepository promotionRepository;
    private final ModuleRepository moduleRepository;
    private final ModulePromotionRepository modulePromotionRepository;
    private final SemestreRepository semestreRepository;
    private final ModulePromotionMapper modulePromotionMapper;
    private final EnseignantRepository enseignantRepository;


    @Transactional
    public void createModulesForPromotion(Long promotionId) {
        // 1. Récupérer la promo
        Promotion promotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée avec l'ID: " + promotionId));
        Filieres filiere = promotion.getFiliere();
        if (filiere == null) {
            throw new IllegalStateException("La promotion " + promotionId + " n'est associée à aucune filière.");
        }

        // 2. Déterminer les semestres à cibler en fonction de la logique
        List<String> targetSemestres = determineTargetSemestres(filiere.getDureeAnnees(), promotion.getAnnee());
        
        if (targetSemestres.isEmpty()) {
            // Aucune action à faire si la combinaison n'est pas gérée
            return;
        }

        // 3. Récupérer les modules de référence de la filière pour les semestres ciblés
        List<Module> modulesToCopy = moduleRepository.findByFiliereAndSemestreIn(filiere, targetSemestres);

        // 4. (Idempotence) Supprimer les anciens ModulePromotion pour cette promotion pour éviter les doublons
        List<ModulePromotion> existingModules = modulePromotionRepository.findByPromotion(promotion);
        modulePromotionRepository.deleteAll(existingModules);

        // 5. Créer les nouvelles instances de ModulePromotion
        List<ModulePromotion> newModulePromotions = new ArrayList<>();
        for (Module sourceModule : modulesToCopy) {
            Semestre semestre = semestreRepository.findByNum(NumeroSemester.valueOf(sourceModule.getSemestre()))
                .orElseThrow(() -> new ResourceNotFoundException("Semestre non trouvé pour " + sourceModule.getSemestre()));

            ModulePromotion newInstance = ModulePromotion.builder()
                    .promotion(promotion)
                    .moduleReference(sourceModule)
                    .semestre(semestre)
                    .code(String.format("%s-%s-%d", sourceModule.getLibelle().substring(0, 3).toUpperCase(), sourceModule.getSemestre(), promotion.getAnnee()))
                    .build();
            newModulePromotions.add(newInstance);
        }

        // 6. Sauvegarder tous les nouveaux modules en une seule fois
        modulePromotionRepository.saveAll(newModulePromotions);
    }

    private List<String> determineTargetSemestres(int dureeFiliere, int anneePromotion) {
        if (dureeFiliere == 3) { // Logique pour filière de 3 ans (type Ingénieur)
            switch (anneePromotion) {
                case 1: return List.of("S1", "S2");
                case 2: return List.of("S3", "S4");
                case 3: return List.of("S5", "S6");
                default: return List.of();
            }
        } else if (dureeFiliere == 2) { // Logique pour filière de 2 ans (type Master)
            switch (anneePromotion) {
                case 1: return List.of("S7", "S8");
                case 2: return List.of("S9", "S10");
                default: return List.of();
            }
        }
        return List.of();
    }
    

    @Transactional(readOnly = true)
    public List<ModulePromotionDto> getModulesByPromotionAndSemester(Long promotionId, Long semestreId) {
        List<ModulePromotion> modules = modulePromotionRepository.findByPromotionIdAndSemestreId(promotionId, semestreId);
        return modules.stream()
                .map(modulePromotionMapper::toDto)
                .collect(Collectors.toList());
    }
    
@Transactional
public void assignEnseignantToModule(Long modulePromotionId, Long enseignantId) {
    
    ModulePromotion modulePromotion = modulePromotionRepository.findById(modulePromotionId)
            .orElseThrow(() -> new ResourceNotFoundException("ModulePromotion not found with ID: " + modulePromotionId));
    
    
    Enseignant enseignant = null;
    if (enseignantId != null) {
        enseignant = enseignantRepository.findById(enseignantId)
            .orElseThrow(() -> new ResourceNotFoundException("Enseignant not found with ID: " + enseignantId));
    }

    
    modulePromotion.setEnseignantResponsable(enseignant);
    modulePromotionRepository.save(modulePromotion);
    
}
}