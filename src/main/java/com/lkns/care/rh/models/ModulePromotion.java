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
public class ModulePromotion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String code; // Ex: "ALG-S1-2023"
    
    @ManyToOne
    private Module moduleReference;
    
    @ManyToOne
    private Semestre semestre;
    
    @ManyToOne
    private Enseignant enseignantResponsable;

    @ManyToOne
    private Promotion promotion;

    
    @OneToMany(mappedBy = "modulePromotion")
    private List<ModuleElement> elements;
    
    @OneToMany(mappedBy = "modulePromotion")
    private List<Note> notes;
    
    // Getters, Setters
}
