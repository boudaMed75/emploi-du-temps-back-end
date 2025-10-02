package com.lkns.care.rh.services;

import com.lkns.care.rh.dto.classes.ClassesDto;
import com.lkns.care.rh.dto.classes.ClassesRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ClassesService {
    // Basic CRUD Operations
    ClassesDto createClasses(ClassesRequest request);
    ClassesDto getClassesById(Long id);
    Page<ClassesDto> getAllClassess(Pageable pageable);
    ClassesDto updateClasses(Long id, ClassesRequest request);
    void deleteClasses(Long id);

    // Specific methods for Classes
    List<ClassesDto> getClassesByPromotionId(Long promotionId);
    String assignStudentsToClasses(Long promotionId); 
}
