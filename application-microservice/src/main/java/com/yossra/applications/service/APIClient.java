package com.yossra.applications.service;

import com.yossra.applications.dto.ApplicationDto;
import com.yossra.applications.dto.TelephoneDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(url = "http://localhost:8080", value = "TELEPHONE")
//@FeignClient(name = "TELEPHONE", fallback = DeptFallback.class)
@FeignClient(name = "TELEPHONE")
public interface APIClient {
    @GetMapping("api/telephones/{telephone-code}")
    TelephoneDto getTelByCode(@PathVariable("telephone-code") String telephoneCode);

}
