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
@RequestMapping("/api/v1/admin/semestres")
@RequiredArgsConstructor
public class AdminSemestreController {
    private final SemestreService semestreService;

    @PostMapping
    public ResponseEntity<SemestreDto> createSemestre(@RequestBody SemestreRequest request) {
        return new ResponseEntity<>(semestreService.createSemestre(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SemestreDto> updateSemestre(@PathVariable Long id, @RequestBody SemestreRequest request) {
        return ResponseEntity.ok(semestreService.updateSemestre(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSemestre(@PathVariable Long id) {
        semestreService.deleteSemestre(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<SemestreDto> getAllSemestres() {
        return semestreService.getAllSemestres();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SemestreDto> getSemestreById(@PathVariable Long id) {
        return ResponseEntity.ok(semestreService.getSemestreById(id));
    }

    @GetMapping("/annee-universitaire/{anneeUniversitaireId}")
    public ResponseEntity<List<SemestreDto>> getSemestresByAnneeUniversitaire(@PathVariable Long anneeUniversitaireId) {
        return ResponseEntity.ok(semestreService.getSemestresByAnneeUniversitaire(anneeUniversitaireId));
    }

    @PostMapping("/generate/{anneeUniversitaireId}")
    public ResponseEntity<Void> generateSemestres(@PathVariable Long anneeUniversitaireId, @RequestParam LocalDate startDate) {
        semestreService.generateAutomaticSemestresForAnnee(anneeUniversitaireId, startDate);
        return ResponseEntity.ok().build();
    }
}
