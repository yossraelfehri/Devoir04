package com.yossra.applications.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yossra.applications.entities.Application;


public interface ApplicationRepository extends JpaRepository<Application,Long> {
}
