package com.yossra.applications.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TelephoneDto {
    private Long id;
    private String telName;
    private String telCode;
}
