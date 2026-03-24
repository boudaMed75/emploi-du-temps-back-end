package com.lkns.care.rh.services;

import com.lkns.care.rh.dao.PromotionRepository;
import com.lkns.care.rh.services.PromotionService; // Import service interface
import com.lkns.care.rh.services.PromotionMapper; // Import mapper
import com.lkns.care.rh.dto.promotion.PromotionDto;
import com.lkns.care.rh.dto.promotion.PromotionRequest;
import com.lkns.care.rh.models.Promotion;
import com.lkns.care.rh.exception.ResourceNotFoundException; // Ensure this class exists
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors; // For .stream().map().collect()

@Service
@RequiredArgsConstructor
@Transactional
public class PromotionServiceImpl implements PromotionService {

    private final PromotionRepository promotionRepository;
    private final PromotionMapper promotionMapper; // Inject mapper

    @Override
    public PromotionDto createPromotion(PromotionRequest request) {
        // Validation example (add more as needed)
        // if (promotionRepository.findByCodePromotion(request.getCodePromotion()).isPresent()) {
        //     throw new IllegalArgumentException("Promotion with code " + request.getCodePromotion() + " already exists.");
        // }
        
        Promotion promotion = promotionMapper.requestToEntity(request);
        Promotion savedPromotion = promotionRepository.save(promotion);
        return promotionMapper.toDto(savedPromotion);
    }

    @Override
    public PromotionDto getPromotionById(Long id) {
        Promotion promotion = promotionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée avec l'id: " + id));
        return promotionMapper.toDto(promotion);
    }

    @Override
    public Page<PromotionDto> getAllPromotions(Pageable pageable) {
        return promotionRepository.findAll(pageable)
                .map(promotionMapper::toDto);
    }

    @Override
    public PromotionDto updatePromotion(Long id, PromotionRequest request) {
        Promotion existingPromotion = promotionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée avec l'id: " + id));

        // Use mapper to update existing entity from request DTO
        promotionMapper.updateEntityFromRequest(existingPromotion, request); 
        
        Promotion updatedPromotion = promotionRepository.save(existingPromotion);
        return promotionMapper.toDto(updatedPromotion);
    }

    @Override
    public void deletePromotion(Long id) {
        if (!promotionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Promotion non trouvée avec l'id: " + id);
        }
        promotionRepository.deleteById(id);
    }

    @Override
    public List<PromotionDto> getPromotionsByFiliereId(Long filiereId) {
        // RECOMMENDATION: For better performance, add a custom query method to your PromotionRepository:
        // List<Promotion> findByFiliereId(Long filiereId);
        // Then use it like:
        // return promotionRepository.findByFiliereId(filiereId).stream().map(promotionMapper::toDto).collect(Collectors.toList());
        
        // Current implementation (in-memory filtering - less performant for large datasets):
        return promotionRepository.findAll().stream()
                .filter(p -> p.getFiliere() != null && p.getFiliere().getId().equals(filiereId))
                .map(promotionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<PromotionDto> getPromotionsByAnneeUniversitaireId(Long anneeId) {
        // RECOMMENDATION: For better performance, add a custom query method to your PromotionRepository:
        // List<Promotion> findByAnneeUniversitaireId(Long anneeId);
        // Then use it like:
        // return promotionRepository.findByAnneeUniversitaireId(anneeId).stream().map(promotionMapper::toDto).collect(Collectors.toList());

        // Current implementation (in-memory filtering - less performant for large datasets):
        return promotionRepository.findAll().stream()
                .filter(p -> p.getAnneeUniversitaire() != null && p.getAnneeUniversitaire().getId().equals(anneeId))
                .map(promotionMapper::toDto)
                .collect(Collectors.toList());
    }
}
