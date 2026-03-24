package com.lkns.care.rh.services.emploiDuTempsServices;

import com.lkns.care.rh.dao.ClassesRepository;
import com.lkns.care.rh.dao.SemestreRepository;
import com.lkns.care.rh.dto.emploiDuTemps.EmploiDuTempsDto;
import com.lkns.care.rh.dto.emploiDuTemps.EmploiDuTempsRequest;
import com.lkns.care.rh.exception.ResourceNotFoundException;
import com.lkns.care.rh.models.Classes;
import com.lkns.care.rh.models.EmploiDuTemps;
import com.lkns.care.rh.models.Semestre;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class EmploiDuTempsMapper {

    private final ClassesRepository classesRepository;
    private final SemestreRepository semestreRepository;
    private final com.lkns.care.rh.services.seanceServices.SeanceMapper seanceMapper; // Inject SeanceMapper

    public EmploiDuTempsDto toDto(EmploiDuTemps emploiDuTemps) {
        return EmploiDuTempsDto.builder()
                .id(emploiDuTemps.getId())
                .classeId(emploiDuTemps.getClasse() != null ? emploiDuTemps.getClasse().getId() : null)
                .classeCode(emploiDuTemps.getClasse() != null ? emploiDuTemps.getClasse().getCode() : null)
                .semestreId(emploiDuTemps.getSemestre() != null ? emploiDuTemps.getSemestre().getId() : null)
                .semestreNum(emploiDuTemps.getSemestre() != null ? emploiDuTemps.getSemestre().getNum().name() : null)
                .seanceDtos(emploiDuTemps.getSeances() != null
                        ? emploiDuTemps.getSeances().stream().map(seanceMapper::toDto).collect(Collectors.toList())
                        : Collections.emptyList())
                .promotionId(emploiDuTemps.getClasse().getPromotion().getId()) 
                .build();
    }

    public EmploiDuTemps toEntity(EmploiDuTempsRequest request) {
        Classes classe = classesRepository.findById(request.getClasseId())
                .orElseThrow(() -> new ResourceNotFoundException("Classe not found with id: " + request.getClasseId()));
        Semestre semestre = semestreRepository.findById(request.getSemestreId())
                .orElseThrow(() -> new ResourceNotFoundException("Semestre not found with id: " + request.getSemestreId()));

        return EmploiDuTemps.builder()
                .classe(classe)
                .semestre(semestre)
                .build();
    }

    public void updateEntityFromRequest(EmploiDuTemps emploiDuTemps, EmploiDuTempsRequest request) {
       

    }
}