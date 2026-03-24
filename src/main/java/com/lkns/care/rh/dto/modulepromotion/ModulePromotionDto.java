package com.lkns.care.rh.dto.modulepromotion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ModulePromotionDto {
    private Long id;
    private String code; // Ex: "ALG-S1-2023"

    // Related entities DTO fields
    private Long moduleReferenceId;
    private String moduleReferenceNom; // e.g., "Algorithmique"

    private Long semestreId;
    private String semestreNom; // e.g., "Semestre 1"

    private Long enseignantResponsableId;
    private String enseignantResponsableNomComplet; // e.g., "Dupont Jean"

    private Long promotionId;
    private String promotionCode; // e.g., "L1 Info 2023"

    
}
