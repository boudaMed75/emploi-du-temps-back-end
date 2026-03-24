package com.lkns.care.rh.controller.admin;

import com.lkns.care.rh.dto.inscription.InscriptionDto;
import com.lkns.care.rh.dto.inscription.InscriptionRequest;
import com.lkns.care.rh.services.InscriptionService;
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
import java.util.Map; 

@RestController
@RequestMapping("/api/v1/admin/inscriptions") 
@PreAuthorize("hasRole('ROLE_ADMIN')")
@RequiredArgsConstructor
public class AdminInscriptionController { 

    private final InscriptionService inscriptionService;

    // --- Basic CRUD Endpoints ---
    @PostMapping
    public ResponseEntity<InscriptionDto> createInscription(@RequestBody InscriptionRequest request) {
        InscriptionDto createdInscription = inscriptionService.createInscription(request);
        return new ResponseEntity<>(createdInscription, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InscriptionDto> getInscriptionById(@PathVariable Long id) {
        return ResponseEntity.ok(inscriptionService.getInscriptionById(id));
    }

    @GetMapping
    public ResponseEntity<Page<InscriptionDto>> getAllInscriptions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String[] sort) {
        Sort sorting = Sort.by(Sort.Direction.fromString(sort[1]), sort[0]);
        Pageable pageable = PageRequest.of(page, size, sorting);
        return ResponseEntity.ok(inscriptionService.getAllInscriptions(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InscriptionDto> updateInscription(@PathVariable Long id, @RequestBody InscriptionRequest request) {
        return ResponseEntity.ok(inscriptionService.updateInscription(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInscription(@PathVariable Long id) {
        inscriptionService.deleteInscription(id);
        return ResponseEntity.noContent().build();
    }

    // --- Specific Inscription Endpoints ---
    // Example: POST /api/admin/inscriptions/auto with JSON: {"etudiantId": 1, "promotionId": 1}
    @PostMapping("/auto")
    public ResponseEntity<InscriptionDto> inscriptionAutomatique(@RequestBody Map<String, Long> requestBody) {
        Long etudiantId = requestBody.get("etudiantId");
        Long promotionId = requestBody.get("promotionId");
        if (etudiantId == null || promotionId == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        InscriptionDto inscriptionDto = inscriptionService.inscriptionAutomatique(etudiantId, promotionId);
        return new ResponseEntity<>(inscriptionDto, HttpStatus.CREATED);
    }

    // Example: POST /api/admin/inscriptions/etudiant-enroll
    // JSON: {"etudiantId": 1, "promotionId": 1, "redoublant": false, "annee": 1}
    @PostMapping("/etudiant-enroll")
    public ResponseEntity<InscriptionDto> etudiantFaitInscription(@RequestBody InscriptionRequest request) {
        InscriptionDto inscriptionDto = inscriptionService.etudiantFaitInscription(
            request.getEtudiantId(), 
            request.getPromotionId(), 
            request.isRedoublant(), 
            request.getAnnee()
        );
        return new ResponseEntity<>(inscriptionDto, HttpStatus.CREATED);
    }
    @GetMapping("/byPromotion/{promotionId}")
    public ResponseEntity<List<InscriptionDto>> getInscriptionsByPromotion(@PathVariable Long promotionId) {
        List<InscriptionDto> inscriptions = inscriptionService.getInscriptionsByPromotion(promotionId);
        return ResponseEntity.ok(inscriptions);
    }
}
