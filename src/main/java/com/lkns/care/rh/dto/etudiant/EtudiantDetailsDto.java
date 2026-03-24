package com.lkns.care.rh.dto.etudiant;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EtudiantDetailsDto {
    // Infos de base de l'étudiant
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String numCarte;
    private String codeMassar;

    // Infos sur sa scolarité actuelle
    private String classeCode;
    private String promotionCode;
    private String filiereNom; // En supposant que l'entité Filiere a un champ 'nom'
    private String anneeUniversitaire; // En supposant que l'entité AnneeUniversitaire a un champ 'annee'
}