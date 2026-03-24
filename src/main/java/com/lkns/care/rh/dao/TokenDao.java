package com.lkns.care.rh.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.lkns.care.rh.models.Token;








@Repository
public interface TokenDao extends JpaRepository<Token,Long> {

    @Query(value = """
        select t from Token t
        where t.utilisateur.id = :id and (t.expired = false or t.revoked = false)
    """)
    List<Token> findAllValidTokenByEmploye(@Param("id") Integer id);

    Optional<Token> findByToken(String token);
    
}
