package com.lkns.care.rh.models;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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

public class Salles {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String code;
    private int capacite;
    
    @Enumerated(EnumType.STRING)
    private TypeSalle type;
    
    @ManyToOne
    private Bloc bloc;
    
    @OneToMany(mappedBy = "salle")
    private List<Seance> seances = new ArrayList<>();
    
    public enum TypeSalle {
        TP, PETITE_AMPHI, GRANDE_AMPHI, COURS_NORMAL
    }
    
    // Getters, Setters

}

