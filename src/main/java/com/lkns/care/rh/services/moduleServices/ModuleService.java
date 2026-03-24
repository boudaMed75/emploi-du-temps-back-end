package com.lkns.care.rh.services.moduleServices;

import java.util.List;

public interface ModuleService {
   List<Module> getModules();

    Module addModule(Module module);

    String deleteModule(Long id);

    Module getModuleById(Long id);

    Module updateModule(Long id, Module module); 
}
