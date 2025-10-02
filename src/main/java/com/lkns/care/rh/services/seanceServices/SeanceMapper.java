package com.lkns.care.rh.services.seanceServices;

import com.lkns.care.rh.dao.EmploiDuTempsRepository;
import com.lkns.care.rh.dao.ModulePromotionRepository;
import com.lkns.care.rh.dao.SalleRepository;

import com.lkns.care.rh.dto.seance.SeanceDto;
import com.lkns.care.rh.dto.seance.SeanceRequest;
import com.lkns.care.rh.exception.ResourceNotFoundException;
import com.lkns.care.rh.models.EmploiDuTemps;
import com.lkns.care.rh.models.ModulePromotion;
import com.lkns.care.rh.models.Seance;
import com.lkns.care.rh.models.Salles;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class SeanceMapper {

    private final ModulePromotionRepository modulePromotionRepository;
    private final SalleRepository sallesRepository;
    private final EmploiDuTempsRepository emploiDuTempsRepository;

    public SeanceDto toDto(Seance seance) {
        return SeanceDto.builder()
                .id(seance.getId())
                .jour(seance.getJour())
                .heureDebut(seance.getHeureDebut().toString())
                .heureFin(seance.getHeureFin().toString())
                .modulePromotionId(seance.getModulePromotion() != null ? seance.getModulePromotion().getId() : null)
                .modulePromotionCode(seance.getModulePromotion() != null ? seance.getModulePromotion().getCode() : null)
                .modulePromotionLibelle(seance.getModulePromotion() != null && seance.getModulePromotion().getModuleReference() != null ? seance.getModulePromotion().getModuleReference().getLibelle() : null)
                .enseignantNomComplet(seance.getModulePromotion() != null && seance.getModulePromotion().getEnseignantResponsable() != null ? seance.getModulePromotion().getEnseignantResponsable().getNom() : null)
                .salleId(seance.getSalle() != null ? seance.getSalle().getId() : null)
                .salleCode(seance.getSalle() != null ? seance.getSalle().getCode() : null)
                .emploiDuTempsId(seance.getEmploiDuTemps() != null ? seance.getEmploiDuTemps().getId() : null)
                .type(seance.getType() != null ? seance.getType().name() : null)
                .build();
    }

    public Seance toEntity(SeanceRequest request) {
        ModulePromotion modulePromotion = modulePromotionRepository.findById(request.getModulePromotionId())
                .orElseThrow(() -> new ResourceNotFoundException("ModulePromotion not found with id: " + request.getModulePromotionId()));
        Salles salle = sallesRepository.findById(request.getSalleId())
                .orElseThrow(() -> new ResourceNotFoundException("Salle not found with id: " + request.getSalleId()));
        EmploiDuTemps emploiDuTemps = emploiDuTempsRepository.findById(request.getEmploiDuTempsId())
                .orElseThrow(() -> new ResourceNotFoundException("EmploiDuTemps not found with id: " + request.getEmploiDuTempsId()));

        return Seance.builder()
                .jour(request.getJour())
                .heureDebut(LocalTime.parse(request.getHeureDebut()))
                .heureFin(LocalTime.parse(request.getHeureFin()))
                .modulePromotion(modulePromotion)
                .salle(salle)
                .emploiDuTemps(emploiDuTemps)
                .type(Seance.TypeSeance.valueOf(request.getType()))
                .build();
    }

    public void updateEntityFromRequest(Seance seance, SeanceRequest request) {
        Optional.ofNullable(request.getJour()).ifPresent(seance::setJour);
        Optional.ofNullable(request.getHeureDebut()).ifPresent(h -> seance.setHeureDebut(LocalTime.parse(h)));
        Optional.ofNullable(request.getHeureFin()).ifPresent(h -> seance.setHeureFin(LocalTime.parse(h)));
        Optional.ofNullable(request.getType()).ifPresent(t -> seance.setType(Seance.TypeSeance.valueOf(t)));

        if (request.getModulePromotionId() != null) {
            ModulePromotion modulePromotion = modulePromotionRepository.findById(request.getModulePromotionId())
                    .orElseThrow(() -> new ResourceNotFoundException("ModulePromotion not found with id: " + request.getModulePromotionId()));
            seance.setModulePromotion(modulePromotion);
        }
        if (request.getSalleId() != null) {
            Salles salle = sallesRepository.findById(request.getSalleId())
                    .orElseThrow(() -> new ResourceNotFoundException("Salle not found with id: " + request.getSalleId()));
            seance.setSalle(salle);
        }
    }
}