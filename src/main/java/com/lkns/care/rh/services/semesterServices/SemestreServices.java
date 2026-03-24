package com.lkns.care.rh.services.semesterServices;

import java.util.List;

import com.lkns.care.rh.models.Semestre;
import com.lkns.care.rh.models.enums.NumeroSemester;

public interface SemestreServices {
    List<Semestre> getSemestres();

    Semestre addSemestre(Semestre semestre);

    String deleteSemestre(Long id);

    Semestre getSemestreById(Long id);

    Semestre updateSemestre(Long id, Semestre semestre);
    List<Semestre>  findSemestreByNum(NumeroSemester numeroSemester);

}
