package com.lkns.care.rh.dto.emploiDuTemps;

import com.lkns.care.rh.dto.classes.ClassesDto; // Assuming you have a ClassesDto
import com.lkns.care.rh.dto.seance.SeanceDto; // We'll create this next
import com.lkns.care.rh.dto.semestre.SemestreDto; // Assuming you have a SemestreDto
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmploiDuTempsDto {
    private Long id;
    private String nom;
    private Long classeId;
    private Long promotionId;
    private String classeCode;
    private Long semestreId;
    private String semestreNum; // e.g., S1, S2
    private List<SeanceDto> seanceDtos;
}