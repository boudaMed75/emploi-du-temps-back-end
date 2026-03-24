package com.lkns.care.rh.dto.modulepromotion;

import lombok.Data;

@Data
public class ModulePromotionRequest {
    private String code;

    private Long moduleReferenceId;
    private Long semestreId;
    private Long enseignantResponsableId;
    private Long promotionId;
}
