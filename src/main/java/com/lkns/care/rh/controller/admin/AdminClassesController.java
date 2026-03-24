package com.lkns.care.rh.controller.admin;

import com.lkns.care.rh.dto.classes.ClassesDto;
import com.lkns.care.rh.dto.classes.ClassesRequest;
import com.lkns.care.rh.exception.ResourceNotFoundException;
import com.lkns.care.rh.services.ClassesService;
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
import java.util.Map; // For custom body if needed for special methods

@RestController
@RequestMapping("/api/v1/admin/classess") // REST endpoint usually plural
@PreAuthorize("hasRole('ROLE_ADMIN')")
@RequiredArgsConstructor
public class AdminClassesController { 

    private final ClassesService classesService;

    // --- Basic CRUD Endpoints ---
    @PostMapping
    public ResponseEntity<ClassesDto> createClasses(@RequestBody ClassesRequest request) {
        ClassesDto createdClasses = classesService.createClasses(request);
        return new ResponseEntity<>(createdClasses, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClassesDto> getClassesById(@PathVariable Long id) {
        return ResponseEntity.ok(classesService.getClassesById(id));
    }

    @GetMapping
    public ResponseEntity<Page<ClassesDto>> getAllClassess(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String[] sort) {
        Sort sorting = Sort.by(Sort.Direction.fromString(sort[1]), sort[0]);
        Pageable pageable = PageRequest.of(page, size, sorting);
        return ResponseEntity.ok(classesService.getAllClassess(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClassesDto> updateClasses(@PathVariable Long id, @RequestBody ClassesRequest request) {
        return ResponseEntity.ok(classesService.updateClasses(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClasses(@PathVariable Long id) {
        classesService.deleteClasses(id);
        return ResponseEntity.noContent().build();
    }

    // --- Specific Classes Endpoints ---
    @GetMapping("/byPromotion/{promotionId}")
    public ResponseEntity<List<ClassesDto>> getClassesByPromotionId(@PathVariable Long promotionId) {
        List<ClassesDto> classes = classesService.getClassesByPromotionId(promotionId);
        return ResponseEntity.ok(classes);
    }

        @PostMapping("/assign-students/{promotionId}")
    public ResponseEntity<String> assignStudentsToClasses(@PathVariable Long promotionId) {
        try {
            classesService.assignStudentsToClasses(promotionId);
            return ResponseEntity.ok("Students successfully assigned to classes for Promotion ID: " + promotionId);
        } catch (ResourceNotFoundException | IllegalStateException | IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An unexpected error occurred: " + e.getMessage());
        }
    }
}
