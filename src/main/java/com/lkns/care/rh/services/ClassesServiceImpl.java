package com.lkns.care.rh.services;
import com.lkns.care.rh.dao.ClassesRepository;
import com.lkns.care.rh.dao.PromotionRepository; 
import com.lkns.care.rh.dao.EtudiantRepository;
import com.lkns.care.rh.dao.InscriptionRepository;
import com.lkns.care.rh.dto.classes.ClassesDto;
import com.lkns.care.rh.dto.classes.ClassesRequest;
import com.lkns.care.rh.models.Classes;
import com.lkns.care.rh.models.Etudiant;
import com.lkns.care.rh.models.Inscription;
import com.lkns.care.rh.models.Promotion;
import com.lkns.care.rh.exception.ResourceNotFoundException; 
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors; 

@Service
@RequiredArgsConstructor
@Transactional
public class ClassesServiceImpl implements ClassesService {

    private final ClassesRepository classesRepository;
    private final ClassesMapper classesMapper; 
    private final PromotionRepository promotionRepository;
    private final EtudiantRepository etudiantRepository; 
    private final InscriptionRepository inscriptionRepository;

    private static final int MIN_STUDENTS_PER_CLASS = 40;
    private static final int MAX_STUDENTS_PER_CLASS = 44;

    @Override
    public ClassesDto createClasses(ClassesRequest request) {
        if (classesRepository.existsByCodeAndPromotionId(request.getCode(), request.getPromotionId())) {
            throw new IllegalArgumentException("Une classe avec ce code existe déjà dans cette promotion.");
        }
        Classes classes = classesMapper.requestToEntity(request);
        Classes savedClasses = classesRepository.save(classes);
        return classesMapper.toDto(savedClasses);
    }

    @Override
    public ClassesDto getClassesById(Long id) {
        Classes classes = classesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Classes non trouvée avec l'id: " + id));
        return classesMapper.toDto(classes);
    }

    @Override
    public Page<ClassesDto> getAllClassess(Pageable pageable) {
        return classesRepository.findAll(pageable)
                .map(classesMapper::toDto);
    }

    @Override
    public ClassesDto updateClasses(Long id, ClassesRequest request) {
        Classes existingClasses = classesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Classes non trouvée avec l'id: " + id));

        // Check for duplicate code within the same promotion
        if (classesRepository.existsByCodeAndPromotionIdAndIdNot(request.getCode(), request.getPromotionId(), id)) {
            throw new IllegalArgumentException("Une autre classe avec ce code existe déjà dans cette promotion.");
        }

        classesMapper.updateEntityFromRequest(existingClasses, request); 
        
        Classes updatedClasses = classesRepository.save(existingClasses);
        return classesMapper.toDto(updatedClasses);
    }

    @Override
    public void deleteClasses(Long id) {
        if (!classesRepository.existsById(id)) {
            throw new ResourceNotFoundException("Classes non trouvée avec l'id: " + id);
        }
       
        classesRepository.deleteById(id);
    }

    // --- Specific methods for Classes ---
    @Override
    public List<ClassesDto> getClassesByPromotionId(Long promotionId) {
        List<Classes> classes = classesRepository.findByPromotionId(promotionId);
        return classes.stream()
                .map(classesMapper::toDto)
                
                .collect(Collectors.toList());
    }

    @Override
     @Transactional
    public String assignStudentsToClasses(Long promotionId) {
        
        Promotion promotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new ResourceNotFoundException("Promotion non trouvée avec l'ID: " + promotionId));

        List<Inscription> inscriptions = new ArrayList<>(); 
        
        inscriptions = inscriptionRepository.findByPromotion(promotion);

        if (inscriptions.isEmpty()) {
            return "Aucune inscription trouvée pour la promotion " + promotion.getCodePromotion() + ". Aucune classe n'a été créée.";
        }

       
        
        Collections.sort(inscriptions, new Comparator<Inscription>() {
            @Override
            public int compare(Inscription i1, Inscription i2) {
               
                String name1 = (i1 != null && i1.getEtudiant() != null) ? i1.getEtudiant().getNom() +  i1.getEtudiant().getPrenom() : "";
                String name2 = (i2 != null && i2.getEtudiant() != null) ? i1.getEtudiant().getNom() +  i1.getEtudiant().getPrenom() : "";
                return name1.compareTo(name2);
            }
        });
        
        List<Classes> existingClasses = classesRepository.findByPromotionId(promotion.getId());
        classesRepository.deleteAll(existingClasses); 
        
        int totalStudents = inscriptions.size();
        int numberOfClasses = (int) Math.ceil((double) totalStudents / MAX_STUDENTS_PER_CLASS);

        
        if (totalStudents > 0 && numberOfClasses * MIN_STUDENTS_PER_CLASS > totalStudents) {
           
            int studentsPerClass = Math.max(MIN_STUDENTS_PER_CLASS, (int) Math.ceil((double) totalStudents / numberOfClasses));

            
            while (studentsPerClass > MAX_STUDENTS_PER_CLASS && numberOfClasses < totalStudents / MIN_STUDENTS_PER_CLASS + 1) {
                numberOfClasses++;
                studentsPerClass = (int) Math.ceil((double) totalStudents / numberOfClasses);
            }

            
            if (totalStudents > 0 && numberOfClasses == 0) {
                numberOfClasses = 1;
            }


            
            if (totalStudents > 0 && totalStudents < MIN_STUDENTS_PER_CLASS) {
                numberOfClasses = 1; 
            } else if (totalStudents > 0) {
                 int minPossibleClasses = (int) Math.ceil((double) totalStudents / MAX_STUDENTS_PER_CLASS);
                 int maxPossibleClasses = (int) Math.floor((double) totalStudents / MIN_STUDENTS_PER_CLASS);

                 if (maxPossibleClasses == 0 && totalStudents > 0) { 
                     numberOfClasses = 1;
                 } else if (minPossibleClasses > maxPossibleClasses) {
                     
                     throw new IllegalArgumentException("Impossible de diviser " + totalStudents + " étudiants en classes de 40 à 44 étudiants. Veuillez ajuster les paramètres ou les inscriptions.");
                 } else {
                    
                     numberOfClasses = minPossibleClasses;
                 }
            }


        } else if (totalStudents == 0) {
            numberOfClasses = 0; 
        }


        List<Classes> newClasses = new ArrayList<>();
        int currentStudentIndex = 0;

        for (int i = 0; i < numberOfClasses; i++) {
            Classes newClass = new Classes();
            newClass.setCode(promotion.getCodePromotion() + "-C" + (i + 1)); 
            newClass.setPromotion(promotion);

            List<Inscription> classInscriptions = new ArrayList<>();
            int studentsToAssign = (int) Math.ceil((double)(totalStudents - currentStudentIndex) / (numberOfClasses - i));

           
            studentsToAssign = Math.max(MIN_STUDENTS_PER_CLASS, Math.min(studentsToAssign, MAX_STUDENTS_PER_CLASS));

            
            if (i == numberOfClasses - 1) {
                studentsToAssign = totalStudents - currentStudentIndex;
            }

            for (int j = 0; j < studentsToAssign; j++) {
                if (currentStudentIndex < totalStudents) {
                    Inscription inscription = inscriptions.get(currentStudentIndex);
                    classInscriptions.add(inscription);
                   
                    
                    currentStudentIndex++;
                }
            }

            newClass.setNbrEleves(classInscriptions.size());
            newClasses.add(newClass);
        }

        
        classesRepository.saveAll(newClasses);
       
        inscriptionRepository.saveAll(inscriptions); 

        promotion.setClasses(newClasses);
        promotionRepository.save(promotion);

        return "La promotion " + promotion.getCodePromotion() + " a été divisée en " + newClasses.size() + " classes.";
    }
}


