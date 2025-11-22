package com.vqn.projectjspbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("com.vqn.projectjspbackend.application.interfaces.repositories")
public class ProjectJspBackEndApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProjectJspBackEndApplication.class, args);
    }
}
