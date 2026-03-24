package com.lkns.care.rh.dto.anneeuniversitaire;

import com.lkns.care.rh.dto.semestre.SemestreDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnneeUniversitaireDto {
    private Long id;
    private String annee;
    private List<SemestreDto> semestres;
}
