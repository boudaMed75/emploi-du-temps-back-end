package com.lkns.care.rh.dto.semestre;

import com.lkns.care.rh.models.enums.NumeroSemester;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SemestreRequest {
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private NumeroSemester num;
    private Long anneeUniversitaireId;
}
