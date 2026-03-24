package com.lkns.care.rh.models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Promotion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String codePromotion; // Ex: "L1 Info 2023"

    private int annee; // Ex: 2023
    
    @ManyToOne
    private Filieres filiere;
    
    
    @ManyToOne
    private AnneeUniversitaire anneeUniversitaire;
    
    @OneToMany(mappedBy = "promotion")
    private List<Classes> classes;
    
    @OneToMany(mappedBy = "promotion")
    private List<Inscription> inscriptions;

    @OneToMany(mappedBy = "promotion")
    private List<ModulePromotion> modulesPromotion;

    
    // Getters, Setters
}