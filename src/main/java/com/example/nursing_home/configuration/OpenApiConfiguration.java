package com.example.nursing_home.configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Nursing Home Management System API")
                        .description("REST API for Nursing Home Management System - Hệ thống quản lý viện dưỡng lão")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Development Team")
                                .email("support@nursinghome.com"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .components(new Components()
                        .addSecuritySchemes("bearer-jwt", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("JWT token for API authentication. " +
                                        "Use /api/auth/login endpoint to get token. " +
                                        "Example: Bearer eyJhbGciOiJIUzUxMiJ9...")))
                .addSecurityItem(new SecurityRequirement().addList("bearer-jwt"));
    }
}
