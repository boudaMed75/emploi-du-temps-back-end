package com.lkns.care.rh.dto.bloc;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BlocDto {
    private Long id;
    private String nom;
    private String localisation;
}

