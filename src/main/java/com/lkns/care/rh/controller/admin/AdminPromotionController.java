package com.lkns.care.rh.controller.admin;

import com.lkns.care.rh.dto.promotion.PromotionDto;
import com.lkns.care.rh.dto.promotion.PromotionRequest;
import com.lkns.care.rh.services.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/promotions")
@PreAuthorize("hasRole('ROLE_ADMIN')")
@RequiredArgsConstructor
public class AdminPromotionController {

    private final PromotionService promotionService;

    @PostMapping
    public ResponseEntity<PromotionDto> createPromotion(@RequestBody PromotionRequest request) {
        PromotionDto createdPromotion = promotionService.createPromotion(request);
        return new ResponseEntity<>(createdPromotion, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PromotionDto> getPromotionById(@PathVariable Long id) {
        return ResponseEntity.ok(promotionService.getPromotionById(id));
    }

    @GetMapping
    public ResponseEntity<Page<PromotionDto>> getAllPromotions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String[] sort) {
        Sort sorting = Sort.by(Sort.Direction.fromString(sort[1]), sort[0]);
        Pageable pageable = PageRequest.of(page, size, sorting);
        return ResponseEntity.ok(promotionService.getAllPromotions(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PromotionDto> updatePromotion(@PathVariable Long id, @RequestBody PromotionRequest request) {
        return ResponseEntity.ok(promotionService.updatePromotion(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePromotion(@PathVariable Long id) {
        promotionService.deletePromotion(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/byFiliere/{filiereId}")
    public ResponseEntity<List<PromotionDto>> getPromotionsByFiliereId(@PathVariable Long filiereId) {
        List<PromotionDto> promotions = promotionService.getPromotionsByFiliereId(filiereId);
        return ResponseEntity.ok(promotions);
    }

    @GetMapping("/byAnneeUniversitaire/{anneeId}")
    public ResponseEntity<List<PromotionDto>> getPromotionsByAnneeUniversitaireId(@PathVariable Long anneeId) {
        List<PromotionDto> promotions = promotionService.getPromotionsByAnneeUniversitaireId(anneeId);
        return ResponseEntity.ok(promotions);
    }
}
