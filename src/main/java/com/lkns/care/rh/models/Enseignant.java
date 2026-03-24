package com.lkns.care.rh.models;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.sql.Date;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Entity
@DiscriminatorValue("ENSEIGNANT")
@Table(name = "Enseignant")
@Data
@EqualsAndHashCode(callSuper = true)
public class Enseignant extends Utilisateur {
    
     private String specialite;
    private boolean estChefDepartement;
    
    @Temporal(TemporalType.DATE)
    private Date dateNominationChef;
    
    @OneToMany(mappedBy = "chef")
    private List<Departement> departementsDiriges = new ArrayList<>();
    
    @OneToMany(mappedBy = "enseignantResponsable")
    private List<ModulePromotion> modulesEnseignes = new ArrayList<>();
    
    @OneToMany(mappedBy = "enseignant")
    private List<ModuleElement> elementsEnseignes = new ArrayList<>();
}