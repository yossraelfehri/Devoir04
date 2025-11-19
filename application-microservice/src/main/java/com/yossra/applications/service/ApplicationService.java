package com.yossra.applications.service;

import com.yossra.applications.dto.APIResponseDto;
import com.yossra.applications.dto.ApplicationDto;

public interface ApplicationService {
    APIResponseDto getApplicationById(Long id);
}

