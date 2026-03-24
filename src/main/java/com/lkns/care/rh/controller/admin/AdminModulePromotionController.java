package com.lkns.care.rh.controller.admin;

import com.lkns.care.rh.dto.modulepromotion.ModulePromotionDto;
import com.lkns.care.rh.services.ModulePromotionService;
import com.lkns.care.rh.services.ModulePromotionServiceImpl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/module-promotions")
@RequiredArgsConstructor
public class AdminModulePromotionController {

    private final ModulePromotionServiceImpl modulePromotionService;

    @PostMapping("/promotion/{promotionId}")
    public ResponseEntity<Void> generateModulesForPromotion(@PathVariable Long promotionId) {
        modulePromotionService.createModulesForPromotion(promotionId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/promotion/{promotionId}/semestre/{semestreId}")
    public ResponseEntity<List<ModulePromotionDto>> getModulesByPromotionAndSemester(
            @PathVariable Long promotionId,
            @PathVariable Long semestreId) {
        
        List<ModulePromotionDto> modules = modulePromotionService.getModulesByPromotionAndSemester(promotionId, semestreId);
        return ResponseEntity.ok(modules);
    }
    // In your ModulePromotionController.javaß
@PutMapping("/{modulePromotionId}/assign-enseignant")
public ResponseEntity<Void> assignEnseignant(
        @PathVariable Long modulePromotionId,
        @RequestBody Long enseignantId) { // MODIFIED: Changed from a DTO to a Long
    
    // The service is now called directly with the enseignantId from the request body
    modulePromotionService.assignEnseignantToModule(modulePromotionId, enseignantId);
    
    return ResponseEntity.ok().build();
}
}