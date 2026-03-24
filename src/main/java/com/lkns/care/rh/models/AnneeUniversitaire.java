package com.lkns.care.rh.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AnneeUniversitaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String annee; // Format: "2023-2024"
    
    @OneToMany(mappedBy = "anneeUniversitaire", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Semestre> semestres;
    
    // Getters, Setters
}