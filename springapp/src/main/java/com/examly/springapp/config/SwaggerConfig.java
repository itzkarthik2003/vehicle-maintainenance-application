package com.examly.springapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
public class SwaggerConfig {
    
    private SecurityScheme createApiKeyScheme() {
        return new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT");
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("VEHICLE SERVICE APPLICATION")
                        .version("1.0")
                        .description(
                                "The Vehicle Service Application API provides a comprehensive solution to manage vehicle servicing "
                                        + "operations for both customer and admin.\n\n"
                                        + "## Key Features:\n"
                                        + "**Customer Services:**\n"
                                        + "- Register and manage user profiles\n"
                                        + "- Book vehicle service appointments\n"
                                        + "- Track service status and history\n"
                                        + "- View available service centers\n\n"
                                        + "**Admin Services:**\n"
                                        + "- Manage service centers and staff\n"
                                        + "- Assign mechanics to service appointments\n"
                                        + "- Update service status and history\n"
                                        + "- View and manage user service requests\n\n"
                                        + "## Technologies:\n"
                                        + "- RESTful API built with Spring Boot and Node.js\n"
                                        + "- Swagger/OpenAPI documentation for clear and interactive API reference"))
                .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"))
                .components(new Components().addSecuritySchemes("Bearer Authentication", createApiKeyScheme()));
    }
}
