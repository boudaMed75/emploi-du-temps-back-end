package com.lkns.care.rh.services.semestreServices;


import com.lkns.care.rh.dao.SemestreRepository;
import com.lkns.care.rh.dto.semestre.SemestreDto;
import com.lkns.care.rh.dto.semestre.SemestreRequest;
import com.lkns.care.rh.exception.ResourceNotFoundException;

import com.lkns.care.rh.models.AnneeUniversitaire;
import com.lkns.care.rh.models.Semestre;
import com.lkns.care.rh.models.enums.NumeroSemester;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SemestreServiceImpl implements SemestreService {

    private final SemestreRepository semestreRepository;
    private final com.lkns.care.rh.repository.AnneeUniversitaireRepository anneeUniversitaireRepository;
    private final com.lkns.care.rh.dto.semestre.SemestreMapper semestreMapper;

    @Override
    public SemestreDto createSemestre(SemestreRequest request) {
        AnneeUniversitaire anneeUniversitaire = anneeUniversitaireRepository.findById(request.getAnneeUniversitaireId())
                .orElseThrow(() -> new ResourceNotFoundException("AnneeUniversitaire not found with id: " + request.getAnneeUniversitaireId()));

        Semestre semestre = Semestre.builder()
                .dateDebut(Date.from(request.getDateDebut().atStartOfDay(ZoneId.systemDefault()).toInstant()))
                .dateFin(Date.from(request.getDateFin().atStartOfDay(ZoneId.systemDefault()).toInstant()))
                .num(request.getNum())
                .anneeUniv(anneeUniversitaire.getAnnee())
                .anneeUniversitaire(anneeUniversitaire)
                .build();

        Semestre savedSemestre = semestreRepository.save(semestre);
        return semestreMapper.toDto(savedSemestre);
    }

    @Override
    public SemestreDto updateSemestre(Long id, SemestreRequest request) {
        Semestre semestre = semestreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Semestre not found with id: " + id));

        AnneeUniversitaire anneeUniversitaire = anneeUniversitaireRepository.findById(request.getAnneeUniversitaireId())
                .orElseThrow(() -> new ResourceNotFoundException("AnneeUniversitaire not found with id: " + request.getAnneeUniversitaireId()));

        semestre.setDateDebut(Date.from(request.getDateDebut().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        semestre.setDateFin(Date.from(request.getDateFin().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        semestre.setNum(request.getNum());
        semestre.setAnneeUniv(anneeUniversitaire.getAnnee());
        semestre.setAnneeUniversitaire(anneeUniversitaire);

        Semestre updatedSemestre = semestreRepository.save(semestre);
        return semestreMapper.toDto(updatedSemestre);
    }

    @Override
    public void deleteSemestre(Long id) {
        Semestre semestre = semestreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Semestre not found with id: " + id));
        semestreRepository.delete(semestre);
    }

    @Override
    public List<SemestreDto> getAllSemestres() {
        try {
            return semestreRepository.findAll().stream()
                    .map(semestreMapper::toDto)
                    .collect(Collectors.toList());
        } catch (Exception e) {
                throw new RuntimeException("Error retrieving semestres: " + e.getMessage(), e);
        }
       
    }

    @Override
    public SemestreDto getSemestreById(Long id) {
        Semestre semestre = semestreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Semestre not found with id: " + id));
        return semestreMapper.toDto(semestre);
    }

    @Override
    public List<SemestreDto> getSemestresByAnneeUniversitaire(Long anneeUniversitaireId) {
        return semestreRepository.findByAnneeUniversitaireId(anneeUniversitaireId).stream()
                .map(semestreMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void generateAutomaticSemestresForAnnee(Long anneeUniversitaireId, LocalDate startDate) {
        AnneeUniversitaire anneeUniversitaire = anneeUniversitaireRepository.findById(anneeUniversitaireId)
                .orElseThrow(() -> new ResourceNotFoundException("AnneeUniversitaire not found with id: " + anneeUniversitaireId));

        // Delete existing semestres
        List<Semestre> existingSemestres = semestreRepository.findByAnneeUniversitaireId(anneeUniversitaireId);
        semestreRepository.deleteAll(existingSemestres);

        // Create first semester (September-January)
        LocalDate sem1Start = startDate;
        LocalDate sem1End = sem1Start.plusMonths(4).minusDays(1);
        
        Semestre semestre1 = Semestre.builder()
                .dateDebut(Date.from(sem1Start.atStartOfDay(ZoneId.systemDefault()).toInstant()))
                .dateFin(Date.from(sem1End.atStartOfDay(ZoneId.systemDefault()).toInstant()))
                .num(NumeroSemester.S1)
                .anneeUniv(anneeUniversitaire.getAnnee())
                .anneeUniversitaire(anneeUniversitaire)
                .build();

        // Create second semester (February-June)
        LocalDate sem2Start = sem1End.plusDays(1);
        LocalDate sem2End = sem2Start.plusMonths(4).minusDays(1);
        
        Semestre semestre2 = Semestre.builder()
                .dateDebut(Date.from(sem2Start.atStartOfDay(ZoneId.systemDefault()).toInstant()))
                .dateFin(Date.from(sem2End.atStartOfDay(ZoneId.systemDefault()).toInstant()))
                .num(NumeroSemester.S2)
                .anneeUniv(anneeUniversitaire.getAnnee())
                .anneeUniversitaire(anneeUniversitaire)
                .build();

        semestreRepository.saveAll(List.of(semestre1, semestre2));
    }
}
