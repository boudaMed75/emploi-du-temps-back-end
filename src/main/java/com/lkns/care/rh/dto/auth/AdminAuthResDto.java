package com.lkns.care.rh.dto.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.lkns.care.rh.models.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class AdminAuthResDto {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private Role role;
    @JsonProperty("access_token")
    private String accessToken;

}