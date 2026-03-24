package com.lkns.care.rh.dto.inscription;

import lombok.Data;

@Data
public class InscriptionRequest {
    private Long etudiantId;
    private Long promotionId;
    private boolean redoublant;
    private int annee; // 1, 2, or 3 for L1, L2, L3
}
