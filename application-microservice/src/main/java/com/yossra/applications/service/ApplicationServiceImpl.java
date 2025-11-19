package com.yossra.applications.service;

import com.yossra.applications.dto.APIResponseDto;
import com.yossra.applications.dto.ApplicationDto;
import com.yossra.applications.dto.TelephoneDto;
import com.yossra.applications.entities.Application;
import com.yossra.applications.repos.ApplicationRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class ApplicationServiceImpl implements ApplicationService {
    @Autowired
    private ApplicationRepository applicationRepository;

    //private WebClient webClient;

    private APIClient apiClient;

    public APIResponseDto getApplicationById(Long id) {
        String tname;
        Application application = applicationRepository.findById(id).get();

        /*TelephoneDto telephoneDto = webClient.get()
                .uri("http://localhost:8080/api/telephones/" + application.getTelCode())
                .retrieve()
                .bodyToMono(TelephoneDto.class)
                .block();*/

        TelephoneDto telephoneDto = apiClient.getTelByCode(application.getTelCode());

        if (telephoneDto == null) {
            tname = "Undefined";
        }else {
            tname = telephoneDto.getTelName();
        }

        ApplicationDto applicationDto= new ApplicationDto(
                application.getId(),
                application.getAppName(),
                application.getVersion(),
                application.getTelCode(),
                tname
        );

        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setApplicationDto(applicationDto);
        apiResponseDto.setTelephoneDto(telephoneDto);

        return apiResponseDto;

    }
}


