package com.lkns.care.rh.services;

import com.lkns.care.rh.dao.InscriptionRepository;
import com.lkns.care.rh.dao.EtudiantRepository;
import com.lkns.care.rh.dao.PromotionRepository;
import com.lkns.care.rh.services.InscriptionService; // Import service interface
import com.lkns.care.rh.services.InscriptionMapper; // Import mapper
import com.lkns.care.rh.dto.inscription.InscriptionDto;
import com.lkns.care.rh.dto.inscription.InscriptionRequest;
import com.lkns.care.rh.models.Inscription;
import com.lkns.care.rh.models.Etudiant;
import com.lkns.care.rh.models.Promotion;
import com.lkns.care.rh.exception.ResourceNotFoundException; // Ensure this class exists
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors; // For .stream().map().collect()

@Service
@RequiredArgsConstructor
@Transactional
public class InscriptionServiceImpl implements InscriptionService {

    private final InscriptionRepository inscriptionRepository;
    private final InscriptionMapper inscriptionMapper; // Inject mapper
    private final EtudiantRepository etudiantRepository; // For fetching Etudiant
    private final PromotionRepository promotionRepository; // For fetching Promotion

    // --- Basic CRUD Operations ---
    @Override
    public InscriptionDto createInscription(InscriptionRequest request) {
        if (inscriptionRepository.existsByEtudiantIdAndPromotionId(request.getEtudiantId(), request.getPromotionId())) {
            throw new IllegalArgumentException("L'étudiant est déjà inscrit à cette promotion.");
        }
        Inscription inscription = inscriptionMapper.requestToEntity(request);
        Inscription savedInscription = inscriptionRepository.save(inscription);
        return inscriptionMapper.toDto(savedInscription);
    }

    @Override
    public InscriptionDto getInscriptionById(Long id) {
        Inscription inscription = inscriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inscription non trouvée avec l'id: " + id));
        return inscriptionMapper.toDto(inscription);
    }

    @Override
    public Page<InscriptionDto> getAllInscriptions(Pageable pageable) {
        return inscriptionRepository.findAll(pageable)
                .map(inscriptionMapper::toDto);
    }

    @Override
    public InscriptionDto updateInscription(Long id, InscriptionRequest request) {
        Inscription existingInscription = inscriptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inscription non trouvée avec l'id: " + id));

        // Check for duplicate inscription if Etudiant or Promotion changes
        if (!existingInscription.getEtudiant().getId().equals(request.getEtudiantId()) || !existingInscription.getPromotion().getId().equals(request.getPromotionId())) {
            if (inscriptionRepository.existsByEtudiantIdAndPromotionId(request.getEtudiantId(), request.getPromotionId())) {
                throw new IllegalArgumentException("L'étudiant est déjà inscrit à cette promotion avec une autre inscription.");
            }
        }

        // Use mapper to update existing entity from request DTO
        inscriptionMapper.updateEntityFromRequest(existingInscription, request); 
        
        Inscription updatedInscription = inscriptionRepository.save(existingInscription);
        return inscriptionMapper.toDto(updatedInscription);
    }

    @Override
    public void deleteInscription(Long id) {
        if (!inscriptionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Inscription non trouvée avec l'id: " + id);
        }
        inscriptionRepository.deleteById(id);
    }

    // --- Specific Inscription methods ---
    @Override
    public InscriptionDto inscriptionAutomatique(Long etudiantId, Long promotionId) {
        // Fetch entities to ensure they exist
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
            .orElseThrow(() -> new ResourceNotFoundException("Étudiant non trouvé avec l'ID: " + etudiantId));
        Promotion promotion = promotionRepository.findById(promotionId)
            .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée avec l'ID: " + promotionId));

        if (inscriptionRepository.existsByEtudiantIdAndPromotionId(etudiantId, promotionId)) {
            throw new IllegalArgumentException("L'étudiant est déjà inscrit à cette promotion.");
        }

        // Create a default inscription: not redoublant, L1
        Inscription newInscription = new Inscription();
        newInscription.setEtudiant(etudiant);
        newInscription.setPromotion(promotion);
        newInscription.setRedoublant(false); // Default for automatic inscription
        newInscription.setAnnee(1); // Default for automatic inscription (L1)

        Inscription savedInscription = inscriptionRepository.save(newInscription);
        return inscriptionMapper.toDto(savedInscription);
    }

    @Override
    public InscriptionDto etudiantFaitInscription(Long etudiantId, Long promotionId, boolean redoublant, int annee) {
        // Fetch entities to ensure they exist
        Etudiant etudiant = etudiantRepository.findById(etudiantId)
            .orElseThrow(() -> new ResourceNotFoundException("Étudiant non trouvé avec l'ID: " + etudiantId));
        Promotion promotion = promotionRepository.findById(promotionId)
            .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée avec l'ID: " + promotionId));

        if (inscriptionRepository.existsByEtudiantIdAndPromotionId(etudiantId, promotionId)) {
            throw new IllegalArgumentException("L'étudiant est déjà inscrit à cette promotion.");
        }

        // Create inscription with student-provided details
        Inscription newInscription = new Inscription();
        newInscription.setEtudiant(etudiant);
        newInscription.setPromotion(promotion);
        newInscription.setRedoublant(redoublant);
        newInscription.setAnnee(annee);

        Inscription savedInscription = inscriptionRepository.save(newInscription);
        return inscriptionMapper.toDto(savedInscription);
    }

    public List<InscriptionDto> getInscriptionsByPromotion(Long promotionId) {
        
        Promotion promotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée avec l'ID: " + promotionId));

        
        List<Inscription> inscriptions = inscriptionRepository.findByPromotion(promotion);

       
        return inscriptions.stream()
                .map(inscriptionMapper::toDto)
                .collect(Collectors.toList());
    }
}
