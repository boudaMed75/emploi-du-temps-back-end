package com.lkns.care.rh.services;

import com.lkns.care.rh.dao.PromotionRepository;
import com.lkns.care.rh.dto.classes.ClassesDto;
import com.lkns.care.rh.dto.classes.ClassesRequest;
import com.lkns.care.rh.models.Classes;
import com.lkns.care.rh.models.Promotion;
import com.lkns.care.rh.services.etudiantService.EtudiantMapper;
import com.lkns.care.rh.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;

import java.util.Collections;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClassesMapper {

    private final PromotionRepository promotionRepository;
    private final EtudiantMapper etudiantMapper;

     public ClassesDto toDto(Classes classes) {
        return ClassesDto.builder()
                .id(classes.getId())
                .code(classes.getCode())
                .nbrEleves(classes.getNbrEleves())
                .promotionId(classes.getPromotion() != null ? classes.getPromotion().getId() : null)
                .promotionCode(classes.getPromotion() != null ? classes.getPromotion().getCodePromotion() : null)
                .etudiantDtos(classes.getEtudiants() != null
                              ? classes.getEtudiants().stream()
                                        .map(etudiantMapper::toDto) 
                                        .collect(Collectors.toList())
                              : Collections.emptyList())
                .build();
    }

    public Classes requestToEntity(ClassesRequest request) {
        Classes classes = new Classes();
        classes.setCode(request.getCode());
        classes.setNbrEleves(request.getNbrEleves());
        
        // Fetch and set associated Promotion entity
        if (request.getPromotionId() != null) {
            Promotion promotion = promotionRepository.findById(request.getPromotionId())
                .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée avec l'ID: " + request.getPromotionId()));
            classes.setPromotion(promotion);
        } else {
            throw new IllegalArgumentException("L'ID de la promotion est obligatoire pour créer une classe.");
        }
        
        return classes;
    }

    public void updateEntityFromRequest(Classes existingClasses, ClassesRequest request) {
        existingClasses.setCode(request.getCode());
        existingClasses.setNbrEleves(request.getNbrEleves());
        
        // Update associated Promotion entity
        if (request.getPromotionId() != null) {
            Promotion promotion = promotionRepository.findById(request.getPromotionId())
                .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée avec l'ID: " + request.getPromotionId()));
            existingClasses.setPromotion(promotion);
        } else {
            throw new IllegalArgumentException("L'ID de la promotion est obligatoire pour la mise à jour.");
        }
    }
}
