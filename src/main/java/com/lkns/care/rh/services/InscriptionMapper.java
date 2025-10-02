package com.lkns.care.rh.services;

import com.lkns.care.rh.dao.EtudiantRepository; // Assuming EtudiantRepository exists in DAO
import com.lkns.care.rh.dao.PromotionRepository; // Assuming PromotionRepository exists in DAO
import com.lkns.care.rh.dto.inscription.InscriptionDto;
import com.lkns.care.rh.dto.inscription.InscriptionRequest;
import com.lkns.care.rh.models.Inscription;
import com.lkns.care.rh.models.Etudiant; // Import for Etudiant entity
import com.lkns.care.rh.models.Promotion; // Import for Promotion entity
import com.lkns.care.rh.exception.ResourceNotFoundException; // Ensure this class exists
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InscriptionMapper {

    private final EtudiantRepository etudiantRepository;
    private final PromotionRepository promotionRepository;

    public InscriptionDto toDto(Inscription inscription) {
        return InscriptionDto.builder()
                .id(inscription.getId())
                .etudiantId(inscription.getEtudiant() != null ? inscription.getEtudiant().getId() : null)
                .etudiantNomComplet(inscription.getEtudiant() != null ? inscription.getEtudiant().getPrenom() + " " + inscription.getEtudiant().getNom() : null)
                .promotionId(inscription.getPromotion() != null ? inscription.getPromotion().getId() : null)
                .promotionCode(inscription.getPromotion() != null ? inscription.getPromotion().getCodePromotion() : null)
                .redoublant(inscription.isRedoublant())
                .annee(inscription.getAnnee())
                .build();
    }

    public Inscription requestToEntity(InscriptionRequest request) {
        Inscription inscription = new Inscription();
        
        // Fetch and set associated Etudiant entity
        if (request.getEtudiantId() != null) {
            Etudiant etudiant = etudiantRepository.findById(request.getEtudiantId())
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant non trouvé avec l'ID: " + request.getEtudiantId()));
            inscription.setEtudiant(etudiant);
        } else {
            // Handle as required if Etudiant is mandatory
            throw new IllegalArgumentException("L'ID de l'étudiant est obligatoire.");
        }
        
        // Fetch and set associated Promotion entity
        if (request.getPromotionId() != null) {
            Promotion promotion = promotionRepository.findById(request.getPromotionId())
                .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée avec l'ID: " + request.getPromotionId()));
            inscription.setPromotion(promotion);
        } else {
            // Handle as required if Promotion is mandatory
            throw new IllegalArgumentException("L'ID de la promotion est obligatoire.");
        }
        
        inscription.setRedoublant(request.isRedoublant());
        inscription.setAnnee(request.getAnnee());
        
        return inscription;
    }

    public void updateEntityFromRequest(Inscription existingInscription, InscriptionRequest request) {
        // Update associated Etudiant entity
        if (request.getEtudiantId() != null) {
            Etudiant etudiant = etudiantRepository.findById(request.getEtudiantId())
                .orElseThrow(() -> new ResourceNotFoundException("Étudiant non trouvé avec l'ID: " + request.getEtudiantId()));
            existingInscription.setEtudiant(etudiant);
        } else {
             throw new IllegalArgumentException("L'ID de l'étudiant est obligatoire pour la mise à jour.");
        }
        
        // Update associated Promotion entity
        if (request.getPromotionId() != null) {
            Promotion promotion = promotionRepository.findById(request.getPromotionId())
                .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée avec l'ID: " + request.getPromotionId()));
            existingInscription.setPromotion(promotion);
        } else {
            throw new IllegalArgumentException("L'ID de la promotion est obligatoire pour la mise à jour.");
        }

        existingInscription.setRedoublant(request.isRedoublant());
        existingInscription.setAnnee(request.getAnnee());
    }
}
