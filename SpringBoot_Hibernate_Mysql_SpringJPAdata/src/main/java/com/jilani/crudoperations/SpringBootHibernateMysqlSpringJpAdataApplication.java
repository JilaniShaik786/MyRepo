package com.jilani.crudoperations;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication(scanBasePackages = "com.jilani")
public class SpringBootHibernateMysqlSpringJpAdataApplication 
        extends SpringBootServletInitializer {

    @Override
    protected SpringApplicationBuilder configure(
            SpringApplicationBuilder application) {
        return application.sources(SpringBootHibernateMysqlSpringJpAdataApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringBootHibernateMysqlSpringJpAdataApplication.class, args);
    }
}




