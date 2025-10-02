package com.lkns.care.rh.controller.admin;

import com.lkns.care.rh.dto.anneeuniversitaire.AnneeUniversitaireDto;
import com.lkns.care.rh.dto.anneeuniversitaire.AnneeUniversitaireRequest;
import com.lkns.care.rh.services.anneeUniversitaireServices.AnneeUniversitaireService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/annees-universitaires")
@PreAuthorize("hasRole('ROLE_ADMIN')")
@RequiredArgsConstructor
public class AdminAnneeUniversitaireController {

    private final AnneeUniversitaireService service;

    @PostMapping
    public ResponseEntity<AnneeUniversitaireDto> create(@RequestBody AnneeUniversitaireRequest request) {
        return new ResponseEntity<>(service.createAnneeUniversitaire(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnneeUniversitaireDto> update(@PathVariable Long id, @RequestBody AnneeUniversitaireRequest request) {
        return ResponseEntity.ok(service.updateAnneeUniversitaire(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteAnneeUniversitaire(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<AnneeUniversitaireDto>> getAll() {
        return ResponseEntity.ok(service.getAllAnneeUniversitaires());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnneeUniversitaireDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getAnneeUniversitaireById(id));
    }

    @GetMapping("/by-annee/{annee}")
    public ResponseEntity<AnneeUniversitaireDto> getByAnnee(@PathVariable String annee) {
        return ResponseEntity.ok(service.getAnneeUniversitaireByAnnee(annee));
    }
}
