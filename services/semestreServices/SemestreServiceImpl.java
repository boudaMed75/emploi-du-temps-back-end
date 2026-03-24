package com.lkns.care.rh.services.semestreServices;

import com.lkns.care.rh.dto.semestre.SemestreDto;
import com.lkns.care.rh.dto.semestre.SemestreRequest;
import com.lkns.care.rh.exception.ResourceNotFoundException;
import com.lkns.care.rh.mapper.SemestreMapper;
import com.lkns.care.rh.models.AnneeUniversitaire;
import com.lkns.care.rh.models.Semestre;
import com.lkns.care.rh.models.enums.NumeroSemester;
import com.lkns.care.rh.repository.AnneeUniversitaireRepository;
import com.lkns.care.rh.repository.SemestreRepository;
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
    private final AnneeUniversitaireRepository anneeUniversitaireRepository;
    private final SemestreMapper semestreMapper;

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

    // Les autres méthodes implémentées ici...
    // (Insérez le reste de l'implémentation du service ici)
}
