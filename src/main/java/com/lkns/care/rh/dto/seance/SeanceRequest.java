package com.lkns.care.rh.dto.seance;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SeanceRequest {
    private Long id; // For updates
    private String jour;
    private String heureDebut; // "HH:MM"
    private String heureFin;   // "HH:MM"
    private Long modulePromotionId;
    private Long salleId;
    private Long emploiDuTempsId; // Link to the parent timetable
    private String type; // String representation of TypeSeance enum
}