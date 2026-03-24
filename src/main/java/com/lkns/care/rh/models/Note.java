package com.lkns.care.rh.models;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private double valeur;
    private boolean valide; // true si module validé
    
    @Temporal(TemporalType.DATE)
    private Date dateEvaluation;
    
    @ManyToOne
    private Etudiant etudiant;
    
    @ManyToOne
    @JoinColumn(name = "module_element_id") // optionnel : nom de la colonne FK
    private ModuleElement moduleElement;
    
    @ManyToOne
    private ModulePromotion modulePromotion;
    
    // Getters, Setters
}
