package com.yossra.applications.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class APIResponseDto {
    private ApplicationDto applicationDto;
    private TelephoneDto telephoneDto;
}

