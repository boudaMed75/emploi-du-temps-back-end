package com.lkns.care.rh.dao;

import com.lkns.care.rh.models.Inscription;
import com.lkns.care.rh.models.Promotion;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InscriptionRepository extends JpaRepository<Inscription, Long> {
   
    Optional<Inscription> findByEtudiantIdAndPromotionId(Long etudiantId, Long promotionId);
    boolean existsByEtudiantIdAndPromotionId(Long etudiantId, Long promotionId);

    List<Inscription> findByPromotion(Promotion promotion);
    
}
