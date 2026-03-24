package com.lkns.care.rh.services.nonDisponibiliteServices;

import java.util.List;

import com.lkns.care.rh.models.NonDisponibilite;

public interface NonDisponibiliteService {
    List<NonDisponibilite> getNonDisponibilites();

    NonDisponibilite addNonDisponibilite(NonDisponibilite nonDisponibilite);

    String deleteNonDisponibilite(Long id);

    NonDisponibilite getNonDisponibiliteById(Long id);

    NonDisponibilite updateNonDisponibilite(Long id, NonDisponibilite nonDisponibilite);
    
}
