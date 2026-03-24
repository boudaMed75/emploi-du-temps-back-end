package com.lkns.care.rh.models;


import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.List;
@Entity
@DiscriminatorValue("ETUDIANT")
@Table(name = "Etudiant")
@Data
@EqualsAndHashCode(callSuper = true)
public class Etudiant extends Utilisateur {
    private String numCarte;

    private String codeMassar ;
    
    @ManyToOne
    private Classes classe;
    
    @OneToMany(mappedBy = "etudiant")
    private List<Note> notes = new ArrayList<>();

    @OneToMany(mappedBy = "etudiant")
    private List<Inscription> inscriptions = new ArrayList<>();
    
    
}

