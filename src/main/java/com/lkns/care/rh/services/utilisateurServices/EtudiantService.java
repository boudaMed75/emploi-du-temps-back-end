// package com.lkns.care.rh.services.utilisateurServices;

// import org.springframework.stereotype.Service;

// import com.lkns.care.rh.models.Etudiant;

// @Service
// public class EtudiantService implements UtilisateurService<Etudiant> {

//     private final EtudiantRepository etudiantRepository;

//     public EtudiantService(etudiantRepository etudiantRepository) {
//         this.etudiantRepository = etudiantRepository;
//     }

//     @Override
//     public Etudiant create(Etudiant etudiant) {
//         return etudiantRepository.save(etudiant);
//     }

//     @Override
//     public Etudiant update(Integer id, Etudiant updated) {
//         Etudiant existing = etudiantRepository.findById(id)
//                 .orElseThrow(() -> new RuntimeException("Etudiant non trouvé"));
//         existing.setNom(updated.getNom());
//         existing.setPrenom(updated.getPrenom());
//         existing.setEmail(updated.getEmail());
//         existing.setMatricule(updated.getMatricule());
//         existing.setNiveau(updated.getNiveau());
//         existing.setSpecialite(updated.getSpecialite());
//         return etudiantRepository.save(existing);
//     }

//     @Override
//     public void delete(Integer id) {
//         etudiantRepository.deleteById(id);
//     }

//     @Override
//     public Etudiant getById(Integer id) {
//         return etudiantRepository.findById(id).orElseThrow(() -> new RuntimeException("Etudiant non trouvé"));
//     }

//     @Override
//     public List<Etudiant> getAll() {
//         return etudiantRepository.findAll();
//     }
// }
