package com.lkns.care.rh.dto.emploiDuTemps;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmploiDuTempsRequest {
    private String nom;
    private Long classeId;
    private Long semestreId;
}