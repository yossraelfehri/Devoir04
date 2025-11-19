package com.yossra.telephone_microservice.restControllers;

import com.yossra.telephone_microservice.config.Configuration;
import com.yossra.telephone_microservice.dto.TelephoneDto;
import com.yossra.telephone_microservice.service.TelephoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.AllArgsConstructor;
@RestController
@RequestMapping("/api/telephones")
public class TelephoneController {
    private TelephoneService telephoneService;

//    @Value("${build.version}")
//    private String buildVersion;
//
//    @Autowired
//    Configuration configuration;


    public TelephoneController(TelephoneService telephoneService) {
        this.telephoneService = telephoneService;
    }


    @GetMapping("{code}")
    public ResponseEntity<TelephoneDto> getTelByCode(@PathVariable("code")
                                                      String code )
    {
        return new ResponseEntity<TelephoneDto>(
                telephoneService.getTelephoneByCode(code),
                HttpStatus.OK);
    }

//    @GetMapping("/version")
//    public ResponseEntity<String> version()
//    {
//        return ResponseEntity.status(HttpStatus.OK).body(buildVersion);
//    }
//
//    @GetMapping("/author")
//    public ResponseEntity<String> retrieveAuthorInfo() {
//        return ResponseEntity.status(HttpStatus.OK)
//                .body(configuration.getName()+" "+configuration.getEmail() );
//    }
}
