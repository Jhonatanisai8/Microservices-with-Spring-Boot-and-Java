package com.microservice.estudiantes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient // indicamos que es el miocroservicio es cliente de eureka
@SpringBootApplication
public class MicroserviceEstudiantesApplication {

    public static void main(String[] args) {
        SpringApplication.run(MicroserviceEstudiantesApplication.class, args);
    }

}
