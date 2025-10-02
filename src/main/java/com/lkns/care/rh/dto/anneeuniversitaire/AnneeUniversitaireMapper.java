package com.lkns.care.rh.dto.anneeuniversitaire;

import com.lkns.care.rh.dto.anneeuniversitaire.AnneeUniversitaireDto;
import com.lkns.care.rh.dto.anneeuniversitaire.AnneeUniversitaireRequest;
import com.lkns.care.rh.dto.semestre.SemestreDto;
import com.lkns.care.rh.dto.semestre.SemestreMapper;
import com.lkns.care.rh.models.AnneeUniversitaire;
import com.lkns.care.rh.models.Semestre;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class AnneeUniversitaireMapper {

    private final SemestreMapper semestreMapper;

    public AnneeUniversitaireDto toDto(AnneeUniversitaire anneeUniversitaire) {
        if (anneeUniversitaire == null) {
            return null;
        }

        return AnneeUniversitaireDto.builder()
                .id(anneeUniversitaire.getId())
                .annee(anneeUniversitaire.getAnnee())
                .semestres(mapSemestresToDto(anneeUniversitaire.getSemestres()))
                .build();
    }

    public AnneeUniversitaire toEntity(AnneeUniversitaireDto dto) {
        if (dto == null) {
            return null;
        }

        return AnneeUniversitaire.builder()
                .id(dto.getId())
                .annee(dto.getAnnee())
                .semestres(mapSemestresToEntity(dto.getSemestres()))
                .build();
    }

    public AnneeUniversitaire requestToEntity(AnneeUniversitaireRequest request) {
        if (request == null) {
            return null;
        }

        return AnneeUniversitaire.builder()
                .annee(request.getAnnee())
                .build();
    }

    private List<Semestre> mapSemestresToEntity(List<SemestreDto> semestreDtos) {
        if (semestreDtos == null) {
            return null;
        }

        return semestreDtos.stream()
                .map(semestreMapper::toEntity)
                .collect(Collectors.toList());
    }

    private List<SemestreDto> mapSemestresToDto(List<Semestre> semestres) {
        if (semestres == null) {
            return null;
        }

        return semestres.stream()
                .map(semestreMapper::toDto)
                .collect(Collectors.toList());
    }
}