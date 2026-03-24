package com.lkns.care.rh.models;

import java.util.ArrayList;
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

public class ModuleElement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String code;
    private String libelle;
    private int volumeHoraire;
    private double coefficient;

    @ManyToOne
    private ModulePromotion modulePromotion;
    
    @ManyToOne
    private Enseignant enseignant;

    @OneToMany(mappedBy = "moduleElement")
    private List<Note> notes;

    
}
