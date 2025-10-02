package com.lkns.care.rh.services;

// Assuming FilieresRepository exists in DAO
 // Assuming AnneeUniversitaireRepository exists in DAO
import com.lkns.care.rh.dao.FiliereRepository;
import com.lkns.care.rh.dto.promotion.PromotionDto;
import com.lkns.care.rh.dto.promotion.PromotionRequest;
import com.lkns.care.rh.models.Promotion;
import com.lkns.care.rh.repository.AnneeUniversitaireRepository;
import com.lkns.care.rh.models.Filieres; // Import for Filiere entity
import com.lkns.care.rh.models.AnneeUniversitaire; // Import for AnneeUniversitaire entity
import com.lkns.care.rh.exception.ResourceNotFoundException; // Ensure this class exists
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PromotionMapper {

    private final FiliereRepository filieresRepository;
    private final AnneeUniversitaireRepository anneeUniversitaireRepository;

    public PromotionDto toDto(Promotion promotion) {
        return PromotionDto.builder()
                .id(promotion.getId())
                .codePromotion(promotion.getCodePromotion())
                .annee(promotion.getAnnee())
                .dureeAnnees(promotion.getFiliere().getDureeAnnees())
                .filiereId(promotion.getFiliere() != null ? promotion.getFiliere().getId() : null)
                .filiereNom(promotion.getFiliere() != null ? promotion.getFiliere().getCode() : null)
                .anneeUniversitaireId(promotion.getAnneeUniversitaire() != null ? promotion.getAnneeUniversitaire().getId() : null)
                .anneeUniversitaireNom(promotion.getAnneeUniversitaire() != null ? promotion.getAnneeUniversitaire().getAnnee() : null)
                .build();
    }

    public Promotion requestToEntity(PromotionRequest request) {
        Promotion promotion = new Promotion();
        promotion.setCodePromotion(request.getCodePromotion());
        promotion.setAnnee(request.getAnnee());
        
        // Fetch and set associated Filiere entity
        if (request.getFiliereId() != null) {
            Filieres filiere = filieresRepository.findById(request.getFiliereId())
                .orElseThrow(() -> new ResourceNotFoundException("Filiere non trouvée avec l'ID: " + request.getFiliereId()));
            promotion.setFiliere(filiere);
        } else {
            promotion.setFiliere(null); // Or handle as required if mandatory
        }
        
        // Fetch and set associated AnneeUniversitaire entity
        if (request.getAnneeUniversitaireId() != null) {
            AnneeUniversitaire anneeUniversitaire = anneeUniversitaireRepository.findById(request.getAnneeUniversitaireId())
                .orElseThrow(() -> new ResourceNotFoundException("AnneeUniversitaire non trouvée avec l'ID: " + request.getAnneeUniversitaireId()));
            promotion.setAnneeUniversitaire(anneeUniversitaire);
        } else {
            promotion.setAnneeUniversitaire(null); // Or handle as required if mandatory
        }
        
        return promotion;
    }

    public void updateEntityFromRequest(Promotion existingPromotion, PromotionRequest request) {
        existingPromotion.setCodePromotion(request.getCodePromotion());
        
        // Update associated Filiere entity
        if (request.getFiliereId() != null) {
            Filieres filiere = filieresRepository.findById(request.getFiliereId())
                .orElseThrow(() -> new ResourceNotFoundException("Filiere non trouvée avec l'ID: " + request.getFiliereId()));
            existingPromotion.setFiliere(filiere);
        } else {
             existingPromotion.setFiliere(null);
        }
        
        // Update associated AnneeUniversitaire entity
        if (request.getAnneeUniversitaireId() != null) {
            AnneeUniversitaire anneeUniversitaire = anneeUniversitaireRepository.findById(request.getAnneeUniversitaireId())
                .orElseThrow(() -> new ResourceNotFoundException("AnneeUniversitaire non trouvée avec l'ID: " + request.getAnneeUniversitaireId()));
            existingPromotion.setAnneeUniversitaire(anneeUniversitaire);
        } else {
            existingPromotion.setAnneeUniversitaire(null);
        }
    }
}
