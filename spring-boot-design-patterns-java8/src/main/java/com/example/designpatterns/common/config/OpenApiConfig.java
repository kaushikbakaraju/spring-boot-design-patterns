package com.example.designpatterns.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI designPatternsOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Spring Boot Design Patterns API - Java 8")
                        .description("All 23 Gang-of-Four design patterns demonstrated with Spring Boot 2.7.x and Java 8")
                        .version("1.0.0")
                        .contact(new Contact().name("Design Patterns Demo").email("demo@example.com")));
    }
}
