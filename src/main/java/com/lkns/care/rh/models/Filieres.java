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

public class Filieres {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String code;
    private String libelle;
    private int dureeAnnees;

    private String semistere;
    
    @ManyToOne
    private Departement departement;
    
    @ManyToOne
    private Enseignant chefFiliere;
    
    @OneToMany(mappedBy = "filiere")
    private List<Module> modulesReference = new ArrayList<>();


    @OneToMany(mappedBy = "filiere")
    private List<Promotion> promotions = new ArrayList<>();
}
