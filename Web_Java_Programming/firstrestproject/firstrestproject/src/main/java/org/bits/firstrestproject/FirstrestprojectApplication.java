package org.bits.firstrestproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
    "org.bits.firstrestproject.controllers",
    "org.bits.firstrestproject.dao",
    "org.bits.firstrestproject.services"
})
@EntityScan(basePackages = {"org.bits.firstrestproject.entity"})
@EnableJpaRepositories(basePackages = {"org.bits.firstrestproject.repository"})
public class FirstrestprojectApplication {

    public static void main(String[] args) {
        SpringApplication.run(FirstrestprojectApplication.class, args);
    }
}
