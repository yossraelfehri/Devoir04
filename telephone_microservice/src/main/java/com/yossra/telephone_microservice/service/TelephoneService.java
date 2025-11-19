package com.yossra.telephone_microservice.service;

import com.yossra.telephone_microservice.dto.TelephoneDto;
public interface TelephoneService {
    TelephoneDto getTelephoneByCode(String code);
}
