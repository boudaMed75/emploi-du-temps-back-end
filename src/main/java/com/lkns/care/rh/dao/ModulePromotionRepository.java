package com.lkns.care.rh.dao;

import com.lkns.care.rh.models.ModulePromotion;
import com.lkns.care.rh.models.Promotion;
import com.lkns.care.rh.models.Semestre;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ModulePromotionRepository extends JpaRepository<ModulePromotion, Long> {
    
    Optional<ModulePromotion> findByCodeAndPromotionIdAndSemestreId(String code, Long promotionId, Long semestreId);
    boolean existsByCodeAndPromotionIdAndSemestreId(String code, Long promotionId, Long semestreId);
    boolean existsByCodeAndPromotionIdAndSemestreIdAndIdNot(String code, Long promotionId, Long semestreId, Long id);

    List<ModulePromotion> findByPromotionId(Long promotionId);
    List<ModulePromotion> findBySemestreId(Long semestreId);
    List<ModulePromotion> findByEnseignantResponsableId(Long enseignantId);
    List<ModulePromotion> findByPromotionAndSemestre(Promotion promotion,Semestre semestre);


    List<ModulePromotion> findByPromotion(Promotion promotion);
    
    // Pour la deuxième fonctionnalité demandée
    List<ModulePromotion> findByPromotionIdAndSemestreId(Long promotionId, Long semestreId);
}
