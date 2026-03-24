// package com.lkns.care.rh.services.helper;

// import java.util.List;

// import org.springframework.stereotype.Component;

// import com.lkns.care.rh.models.Classe;
// import com.lkns.care.rh.models.Departement;
// import com.lkns.care.rh.models.ElementDeModule;
// import com.lkns.care.rh.models.Enseignant;
// import com.lkns.care.rh.models.Filiere;
// import com.lkns.care.rh.models.Salle;
// import com.lkns.care.rh.models.Semestre;
// import com.lkns.care.rh.services.ElementDeModuleService.ElementDeModuleService;
// import com.lkns.care.rh.services.EnseignantService.EnseignantService;
// import com.lkns.care.rh.services.FiliereServices.FiliereServices;
// import com.lkns.care.rh.services.classeServices.ClasseServices;
// import com.lkns.care.rh.services.departementServices.DepartementServices;
// import com.lkns.care.rh.services.moduleServices.ModuleService;
// import com.lkns.care.rh.services.salleServices.SalleServices;
// import com.lkns.care.rh.services.semesterServices.SemestreServices;

// import lombok.AllArgsConstructor;

// @Component
// @AllArgsConstructor

// public class LoadDataFromDb {


//     public static List<Salle> rooms;
//     public static List<Enseignant> professors;
//     public static List<Classe> classes;
//     public static List<Semestre> semestres;
//     public static List<Module> modules;
//     public static List<ElementDeModule> elementsDeModule;
//     public static List<Filiere> filieres;
//     public static List<Departement> departements;
//     private final SalleServices salleService;
//     private final EnseignantService enseignantService;
//     private final ClasseServices classeService;
//     private final SemestreServices semestreService;
//     private final ModuleService moduleService;
//     private final ElementDeModuleService elementDeModuleService;
//     private final FiliereServices filiereService;
//     private final DepartementServices departementService;

//      public void loadDataFromDatabase() {
//         // Retrieve the data from the services
//         rooms = salleService.getSalles();
//         professors = enseignantService.getAllEnseignants();
//         classes = classeService.getClasses();
//         semestres = semestreService.getSemestres();
//         modules = moduleService.getModules();
//         elementsDeModule = elementDeModuleService.getElementDeModule();
//         filieres = filiereService.getFilieres();
//         departements = departementService.getDepartements();
//     }
    
// }
