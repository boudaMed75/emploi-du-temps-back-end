package com.lkns.care.rh.services.anneeUniversitaireServices;

import com.lkns.care.rh.dto.anneeuniversitaire.AnneeUniversitaireDto;
import com.lkns.care.rh.dto.anneeuniversitaire.AnneeUniversitaireRequest;
import com.lkns.care.rh.exception.ResourceNotFoundException;
import com.lkns.care.rh.models.AnneeUniversitaire;
import com.lkns.care.rh.repository.AnneeUniversitaireRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnneeUniversitaireServiceImpl implements AnneeUniversitaireService {

    private final AnneeUniversitaireRepository repository;
    private final com.lkns.care.rh.dto.anneeuniversitaire.AnneeUniversitaireMapper mapper;

    @Override
    public AnneeUniversitaireDto createAnneeUniversitaire(AnneeUniversitaireRequest request) {
        AnneeUniversitaire annee = AnneeUniversitaire.builder()
                .annee(request.getAnnee())
                .build();
        return mapper.toDto(repository.save(annee));
    }

    @Override
    public AnneeUniversitaireDto updateAnneeUniversitaire(Long id, AnneeUniversitaireRequest request) {
        AnneeUniversitaire existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Année universitaire non trouvée"));
        existing.setAnnee(request.getAnnee());
        return mapper.toDto(repository.save(existing));
    }

    @Override
    public void deleteAnneeUniversitaire(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<AnneeUniversitaireDto> getAllAnneeUniversitaires() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public AnneeUniversitaireDto getAnneeUniversitaireById(Long id) {
        return mapper.toDto(repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Année universitaire non trouvée")));
    }

    @Override
    public AnneeUniversitaireDto getAnneeUniversitaireByAnnee(String annee) {
        return mapper.toDto(repository.findByAnnee(annee)
                .orElseThrow(() -> new ResourceNotFoundException("Année universitaire non trouvée")));
    }
}
