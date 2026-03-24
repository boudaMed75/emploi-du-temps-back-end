package com.lkns.care.rh.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.lkns.care.rh.models.Enseignant;
import com.lkns.care.rh.models.Utilisateur;

@Repository
public interface UtilisateurDao extends JpaRepository<Utilisateur,Long> {

    // Basic query method
    Optional<Utilisateur> findByEmail(String email);
    
    // Explicit query version (alternative)
    @Query("SELECT u FROM Utilisateur u WHERE u.email = :email")
    Optional<Utilisateur> findUserByEmail(String email);
    
    // Example of exists check
    boolean existsByEmail(String email);


    @Query("SELECT u FROM Utilisateur u WHERE u.role = ?1")
    Page<Enseignant> findUsersByRole(String role, Pageable pageable);


    @Query("SELECT e FROM Utilisateur e WHERE (e.nom LIKE %?1% OR e.prenom LIKE %?1%) AND e.role = 'PROF'")
    Page<Enseignant> searchWithPagination(String keyword, Pageable pageable);

    @Query("SELECT u FROM Utilisateur u WHERE u.role = ?1")
    List<Enseignant> findAllByRole(String role);
    @Query("SELECT u FROM Utilisateur u WHERE u.role = 'PROF' AND (u.nom LIKE %?1% OR u.prenom LIKE %?1%)")
    List<Enseignant> findEnseignantByNom(String nom);
}