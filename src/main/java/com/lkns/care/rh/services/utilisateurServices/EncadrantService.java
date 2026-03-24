// package com.lkns.care.rh.services.utilisateurServices;

// import org.springframework.stereotype.Service;

// @Service
// public class EncadrantService implements UtilisateurService<Encadrant> {

//     private final EncadrantRepository repository;

//     public EncadrantService(EncadrantRepository repository) {
//         this.repository = repository;
//     }

//     @Override
//     public Encadrant create(Encadrant e) {
//         return repository.save(e);
//     }

//     @Override
//     public Encadrant update(Integer id, Encadrant updated) {
//         Encadrant existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Encadrant non trouvé"));
//         existing.setNom(updated.getNom());
//         existing.setPrenom(updated.getPrenom());
//         existing.setEmail(updated.getEmail());
//         existing.setDomaineExpertise(updated.getDomaineExpertise());
//         return repository.save(existing);
//     }

//     @Override
//     public void delete(Integer id) {
//         repository.deleteById(id);
//     }

//     @Override
//     public Encadrant getById(Integer id) {
//         return repository.findById(id).orElseThrow(() -> new RuntimeException("Encadrant non trouvé"));
//     }

//     @Override
//     public List<Encadrant> getAll() {
//         return repository.findAll();
//     }
// }
