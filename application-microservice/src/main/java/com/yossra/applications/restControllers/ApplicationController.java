package com.yossra.applications.restControllers;
import com.yossra.applications.config.Configuration;
import com.yossra.applications.dto.APIResponseDto;
import com.yossra.applications.dto.ApplicationDto;
import com.yossra.applications.service.ApplicationServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/applications")
@AllArgsConstructor
public class ApplicationController {

    private ApplicationServiceImpl applicationService;

    @Autowired
    Configuration configuration;

    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getApplicationById(@PathVariable("id") Long id) {
        return new ResponseEntity<APIResponseDto>(
                applicationService.getApplicationById(id),
                HttpStatus.OK
        );
    }

    @GetMapping("/author")
    public ResponseEntity<String> retrieveAuthorInfo() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(configuration.getName()+" "+configuration.getEmail() );
    }
}
