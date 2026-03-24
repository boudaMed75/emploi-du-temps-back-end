package com.lkns.care.rh.dto.promotion;

import lombok.Data;

@Data
public class PromotionRequest {
    private String codePromotion;
    private Long filiereId;
    private int annee;
    private Long anneeUniversitaireId;
}
