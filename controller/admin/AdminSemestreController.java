package com.lkns.care.rh.controller.admin;

import com.lkns.care.rh.dto.semestre.SemestreDto;
import com.lkns.care.rh.dto.semestre.SemestreRequest;
import com.lkns.care.rh.services.semestreServices.SemestreService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/admin/semestres")
@RequiredArgsConstructor
public class AdminSemestreController {

    private final SemestreService semestreService;

    @PostMapping
    public ResponseEntity<SemestreDto> createSemestre(@RequestBody SemestreRequest request) {
        SemestreDto createdSemestre = semestreService.createSemestre(request);
        return new ResponseEntity<>(createdSemestre, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SemestreDto> updateSemestre(@PathVariable Long id, @RequestBody SemestreRequest request) {
        SemestreDto updatedSemestre = semestreService.updateSemestre(id, request);
        return ResponseEntity.ok(updatedSemestre);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSemestre(@PathVariable Long id) {
        semestreService.deleteSemestre(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<SemestreDto>> getAllSemestres() {
        List<SemestreDto> semestres = semestreService.getAllSemestres();
        return ResponseEntity.ok(semestres);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SemestreDto> getSemestreById(@PathVariable Long id) {
        SemestreDto semestre = semestreService.getSemestreById(id);
        return ResponseEntity.ok(semestre);
    }

    @GetMapping("/annee-universitaire/{anneeUniversitaireId}")
    public ResponseEntity<List<SemestreDto>> getSemestresByAnneeUniversitaire(@PathVariable Long anneeUniversitaireId) {
        List<SemestreDto> semestres = semestreService.getSemestresByAnneeUniversitaire(anneeUniversitaireId);
        return ResponseEntity.ok(semestres);
    }

    @PostMapping("/generate/{anneeUniversitaireId}")
    public ResponseEntity<Void> generateSemestres(
            @PathVariable Long anneeUniversitaireId,
            @RequestParam LocalDate startDate) {
        semestreService.generateAutomaticSemestresForAnnee(anneeUniversitaireId, startDate);
        return ResponseEntity.ok().build();
    }
}
