package com.yossra.applications.service;


import com.yossra.applications.dto.TelephoneDto;
import org.springframework.stereotype.Component;

@Component
public class DeptFallback implements APIClient {
    @Override
    public TelephoneDto getTelByCode(String telephoneCode) {
        return null;
    }

}
