package com.lkns.care.rh.controller.etudiant;



import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.lkns.care.rh.dto.etudiant.EtudiantDetailsDto;
import com.lkns.care.rh.services.etudiantService.EtudiantService;

@RestController
@RequestMapping("/api/v1/etudiants")
@RequiredArgsConstructor
public class EtudiantController {

    private final EtudiantService etudiantInfoService;

    @GetMapping("/details")
    public ResponseEntity<EtudiantDetailsDto> getEtudiantDetails() {
        EtudiantDetailsDto details = etudiantInfoService.getEtudiantDetails();
        return ResponseEntity.ok(details);
    }
}