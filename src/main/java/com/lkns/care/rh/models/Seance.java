package com.lkns.care.rh.models;

import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity

public class Seance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String jour; 
    private LocalTime heureDebut;
    private LocalTime heureFin;
    
    @ManyToOne
    private ModulePromotion modulePromotion;
    
    @ManyToOne
    private Salles salle;
    
    @ManyToOne
    private EmploiDuTemps emploiDuTemps;
    
    @Enumerated(EnumType.STRING)
    private TypeSeance type;
    
    public enum TypeSeance {
        COURS, TD, TP, EXAMEN
    }
    
    
}

