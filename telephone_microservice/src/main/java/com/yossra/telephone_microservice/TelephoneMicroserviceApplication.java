package com.yossra.telephone_microservice;

import com.yossra.telephone_microservice.entities.Telephone;
import com.yossra.telephone_microservice.repos.TelephoneRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TelephoneMicroserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TelephoneMicroserviceApplication.class, args);
	}

    @Bean
    CommandLineRunner commandLineRunner(TelephoneRepository telephoneRepository) {
        return args -> {
            telephoneRepository.save(Telephone.builder()
                    .telName("iPhone 15 Pro")
                    .telCode("APL15P")
                    .build());

            telephoneRepository.save(Telephone.builder()
                    .telName("Samsung Galaxy S24")
                    .telCode("SMS24")
                    .build());

            /*telephoneRepository.save(Telephone.builder()
                    .telName("Xiaomi Redmi Note 13")
                    .telCode("XRN13")
                    .build());

            telephoneRepository.save(Telephone.builder()
                    .telName("Huawei P60 Pro")
                    .telCode("HWP60")
                    .build());*/

        };
    }

}
