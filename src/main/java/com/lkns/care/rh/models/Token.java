package com.lkns.care.rh.models;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Token {
    

    @Id
    @GeneratedValue
    public Long id;
  
    @Column(unique = true)
    private String token;
  
  
    
    public String tokenType = "BEARER";
  
    public boolean revoked;
  
    public boolean expired;
  
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "utilisateur_id")
    public Utilisateur utilisateur;


    private Boolean isRevoked(){
        return revoked;
    }

    private Boolean isExpired(){
        return expired;
    }   
}
