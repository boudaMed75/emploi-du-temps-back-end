package com.lkns.care.rh.dto.classes;

import lombok.Data;

@Data
public class ClassesRequest {
    private String code;
    private int nbrEleves;
    private Long promotionId; // Mandatory for creating classes within a promotion
}
