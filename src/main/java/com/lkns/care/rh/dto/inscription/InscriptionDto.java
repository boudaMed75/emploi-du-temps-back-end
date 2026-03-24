package com.lkns.care.rh.dto.inscription;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InscriptionDto {
    private Long id;
    private Long etudiantId;
    private String etudiantNomComplet; // Full name of the student
    private Long promotionId;
    private String promotionCode; // Code of the promotion
    private boolean redoublant;
    private int annee; // 1, 2, or 3 for L1, L2, L3
}
