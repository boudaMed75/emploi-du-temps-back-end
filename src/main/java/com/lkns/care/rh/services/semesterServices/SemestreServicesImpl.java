package com.lkns.care.rh.services.semesterServices;

import java.util.List;

import org.springframework.stereotype.Service;

import com.lkns.care.rh.models.Semestre;
import com.lkns.care.rh.models.enums.NumeroSemester;

import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor

public class SemestreServicesImpl implements SemestreServices{

    @Override
    public List<Semestre> getSemestres() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getSemestres'");
    }

    @Override
    public Semestre addSemestre(Semestre semestre) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addSemestre'");
    }

    @Override
    public String deleteSemestre(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteSemestre'");
    }

    @Override
    public Semestre getSemestreById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getSemestreById'");
    }

    @Override
    public Semestre updateSemestre(Long id, Semestre semestre) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateSemestre'");
    }

    @Override
    public List<Semestre> findSemestreByNum(NumeroSemester numeroSemester) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findSemestreByNum'");
    }
    
}
