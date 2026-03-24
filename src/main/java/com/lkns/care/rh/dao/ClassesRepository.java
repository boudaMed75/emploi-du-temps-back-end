package com.lkns.care.rh.dao;

import com.lkns.care.rh.models.Classes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClassesRepository extends JpaRepository<Classes, Long> {
    // Basic CRUD methods are provided by JpaRepository.
    // Add custom query methods if needed, e.g.:
    List<Classes> findByPromotionId(Long promotionId);
    Optional<Classes> findByCodeAndPromotionId(String code, Long promotionId);
    boolean existsByCodeAndPromotionId(String code, Long promotionId);
    boolean existsByCodeAndPromotionIdAndIdNot(String code, Long promotionId, Long id);
}
