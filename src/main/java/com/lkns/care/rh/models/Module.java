package com.lkns.care.rh.models;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Module {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int volumeHoraire;
    private String libelle;
    private boolean isSeperated;
    private boolean isMetuale;

    private String semestre;
    
    @OneToMany(mappedBy = "module", fetch = FetchType.EAGER)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Collection<ElementDeModule> elementDeModules = new ArrayList<>();



    @ManyToOne
    private Semestre semestreReference; 
    
    @ManyToOne
    private Filieres filiere;

    @OneToMany(mappedBy = "moduleReference")
    private List<ModulePromotion> promotions = new ArrayList<>();
    
}
