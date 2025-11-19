package com.yossra.applications.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor

public class ApplicationDto {
    private Long id;
    private String appName;
    private String version;
    private String telCode;
    private String telName;
}
