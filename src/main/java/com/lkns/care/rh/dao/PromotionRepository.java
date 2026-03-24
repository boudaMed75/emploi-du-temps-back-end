package com.lkns.care.rh.dao;

import com.lkns.care.rh.models.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Long> {
    // Basic CRUD methods are provided by JpaRepository.
    // Add custom query methods if needed, e.g.:
    // Optional<Promotion> findByCodePromotion(String codePromotion);
    // List<Promotion> findByFiliereId(Long filiereId);
    // List<Promotion> findByAnneeUniversitaireId(Long anneeId);
}
