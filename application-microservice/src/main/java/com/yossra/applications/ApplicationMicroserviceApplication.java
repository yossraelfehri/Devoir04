package com.yossra.applications;

import com.yossra.applications.entities.Application;
import com.yossra.applications.repos.ApplicationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@EnableFeignClients
@SpringBootApplication
public class ApplicationMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApplicationMicroserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(ApplicationRepository applicationRepository) {
        return args -> {
            applicationRepository.save(Application.builder()
                    .appName("WhatsApp")
                    .version("2.3.1")
                    .telCode("APL15P")
                    .build());
        };
    }


}
