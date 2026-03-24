package com.lkns.care.rh.dto.promotion;

import java.util.List;

import com.lkns.care.rh.models.ModulePromotion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PromotionDto {
    private Long id;
    private String codePromotion;
    private Long filiereId;
    private String filiereNom;
    private Long anneeUniversitaireId;
    private String anneeUniversitaireNom;
    private int annee;
    private int dureeAnnees;

    private List<ModulePromotion> modulePromotions;
}
