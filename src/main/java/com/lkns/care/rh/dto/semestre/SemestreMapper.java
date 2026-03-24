package com.lkns.care.rh.dto.semestre;

import com.lkns.care.rh.dto.semestre.SemestreDto;
import com.lkns.care.rh.models.Semestre;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

@Component
public class SemestreMapper {

    public SemestreDto toDto(Semestre semestre) {
        if (semestre == null) {
            return null;
        }

        return SemestreDto.builder()
                .id(semestre.getId())
                .dateDebut(convertToLocalDate(semestre.getDateDebut()))
                .dateFin(convertToLocalDate(semestre.getDateFin()))
                .num(semestre.getNum())
                .anneeUniv(semestre.getAnneeUniv())
                .anneeUniversitaireId(semestre.getAnneeUniversitaire() != null ? 
                                      semestre.getAnneeUniversitaire().getId() : null)
                .build();
    }

    public Semestre toEntity(SemestreDto semestreDto) {
        if (semestreDto == null) {
            return null;
        }

        return Semestre.builder()
                .id(semestreDto.getId())
                .dateDebut(convertToDate(semestreDto.getDateDebut()))
                .dateFin(convertToDate(semestreDto.getDateFin()))
                .num(semestreDto.getNum())
                .anneeUniv(semestreDto.getAnneeUniv())
                .build();
    }

    private LocalDate convertToLocalDate(Date date) {
        return date != null ? date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate() : null;
    }

    private Date convertToDate(LocalDate localDate) {
        return localDate != null ? Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant()) : null;
    }
}