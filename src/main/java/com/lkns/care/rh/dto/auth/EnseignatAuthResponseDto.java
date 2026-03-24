package com.lkns.care.rh.dto.auth;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class EnseignatAuthResponseDto extends AdminAuthResDto {
    private String specialite;
}
