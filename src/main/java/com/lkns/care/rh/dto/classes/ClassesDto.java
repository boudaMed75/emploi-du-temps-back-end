package com.lkns.care.rh.dto.classes;

import java.util.List;

import com.lkns.care.rh.dto.etudiant.EtudiantDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClassesDto {
    private Long id;
    private String code;
    private int nbrEleves;
    private Long promotionId;
    private String promotionCode;
    
    private List<EtudiantDto> etudiantDtos;
}
