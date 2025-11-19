package com.yossra.telephone_microservice.repos;

import com.yossra.telephone_microservice.entities.Telephone;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TelephoneRepository extends JpaRepository<Telephone, Long> {
    Telephone findByTelCode(String code);
}
