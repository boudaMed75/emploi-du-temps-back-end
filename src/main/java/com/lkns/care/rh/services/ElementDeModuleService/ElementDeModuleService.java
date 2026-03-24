package com.lkns.care.rh.services.ElementDeModuleService;

import java.util.List;

import com.lkns.care.rh.models.ElementDeModule;

public interface ElementDeModuleService {
    List<ElementDeModule> getElementDeModule();

    ElementDeModule addElementDeModule(ElementDeModule elementDeModule);

    String deleteElementDeModule(Long id);

    ElementDeModule getElementDeModuleById(Long id);

    ElementDeModule updateElementDeModule(Long id, ElementDeModule elementDeModule);

    List<ElementDeModule> getEmploisByClasse(Long classeId);
}
