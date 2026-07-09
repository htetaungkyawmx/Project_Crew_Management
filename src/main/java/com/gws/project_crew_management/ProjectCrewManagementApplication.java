package com.gws.project_crew_management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableJpaAuditing
@EnableScheduling
public class ProjectCrewManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProjectCrewManagementApplication.class, args);
    }
}
