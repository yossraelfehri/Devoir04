package com.yossra.telephone_microservice.service;

import com.yossra.telephone_microservice.dto.TelephoneDto;
import com.yossra.telephone_microservice.entities.Telephone;
import com.yossra.telephone_microservice.repos.TelephoneRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class TelephoneServiceImpl implements TelephoneService {

    private TelephoneRepository telephoneRepository;

    @Override
    public TelephoneDto getTelephoneByCode(String code) {
        Telephone tel = telephoneRepository.findByTelCode(code);
        TelephoneDto telephoneDto = new TelephoneDto(
                tel.getId(),
                tel.getTelName(),
                tel.getTelCode()
        );
        return telephoneDto;
    }
}
