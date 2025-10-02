package com.lkns.care.rh.dto.seance;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SeanceDto {
    private Long id;
    private String jour;
    private String heureDebut; 
    private String heureFin;   
    private Long modulePromotionId;
    private String modulePromotionCode;
    private String modulePromotionLibelle; 
    private String enseignantNomComplet; 
    private Long salleId;
    private String salleCode;
    private Long emploiDuTempsId;
    private String type;
}