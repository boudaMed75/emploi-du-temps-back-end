package com.lkns.care.rh.controller.admin;

import com.lkns.care.rh.dto.emploiDuTemps.EmploiDuTempsDto;
import com.lkns.care.rh.dto.emploiDuTemps.EmploiDuTempsRequest;
import com.lkns.care.rh.dto.seance.SeanceRequest;
import com.lkns.care.rh.exception.EntityAlreadyExistsException;
import com.lkns.care.rh.exception.ResourceNotFoundException;
import com.lkns.care.rh.services.emploiDuTempsServices.EmploiDuTempsService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/emploidutemps")
@PreAuthorize("hasRole('ROLE_ADMIN')")
@RequiredArgsConstructor
public class AdminEmploiDuTempsController {

    private final EmploiDuTempsService emploiDuTempsService;

    // --- EmploiDuTemps CRUD ---
    @GetMapping
    public ResponseEntity<List<EmploiDuTempsDto>> getAllEmploiDuTemps() {
        return ResponseEntity.ok(emploiDuTempsService.getAllEmploiDuTemps());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmploiDuTempsDto> getEmploiDuTempsById(@PathVariable Long id) {
        System.out.println("Fetching EmploiDuTemps with ID: " + id);
        return ResponseEntity.ok(emploiDuTempsService.getEmploiDuTempsById(id));
    }

    @PostMapping
    public ResponseEntity<EmploiDuTempsDto> createEmploiDuTemps(@RequestBody EmploiDuTempsRequest request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(emploiDuTempsService.createEmploiDuTemps(request));
        } catch (EntityAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(null); // Or return error DTO
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmploiDuTempsDto> updateEmploiDuTemps(@PathVariable Long id, @RequestBody EmploiDuTempsRequest request) {
        return ResponseEntity.ok(emploiDuTempsService.updateEmploiDuTemps(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmploiDuTemps(@PathVariable Long id) {
        emploiDuTempsService.deleteEmploiDuTemps(id);
        return ResponseEntity.noContent().build();
    }

    // --- Seance CRUD (for manual addition/update) ---
    @PostMapping("/seances")
    public ResponseEntity<EmploiDuTempsDto> addSeanceToEmploiDuTemps(@RequestBody SeanceRequest request) {
        try {
            emploiDuTempsService.addSeance(request);
            // Re-fetch the parent EDT to return updated list of seances
            return ResponseEntity.status(HttpStatus.CREATED).body(emploiDuTempsService.getEmploiDuTempsById(request.getEmploiDuTempsId()));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (EntityAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(null); // Return specific error message in body if desired
        }
    }

    @PutMapping("/seances/{seanceId}")
    public ResponseEntity<EmploiDuTempsDto> updateSeance(@PathVariable Long seanceId, @RequestBody SeanceRequest request) {
        try {
            emploiDuTempsService.updateSeance(seanceId, request);
            // Re-fetch the parent EDT to return updated list of seances
            return ResponseEntity.ok(emploiDuTempsService.getEmploiDuTempsById(request.getEmploiDuTempsId()));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (EntityAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
        }
    }

    @DeleteMapping("/seances/{seanceId}")
    public ResponseEntity<Void> deleteSeance(@PathVariable Long seanceId) {
        emploiDuTempsService.deleteSeance(seanceId);
        return ResponseEntity.noContent().build();
    }

    
    @PostMapping("/generate/{classeId}/{semestreId}")
    public ResponseEntity<EmploiDuTempsDto> generateEmploiDuTemps(
            @PathVariable Long classeId,
            @PathVariable Long semestreId) {
        try {
            return ResponseEntity.ok(emploiDuTempsService.generateAutomaticTimetable(classeId, semestreId));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        } catch (EntityAlreadyExistsException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(null); 
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
}