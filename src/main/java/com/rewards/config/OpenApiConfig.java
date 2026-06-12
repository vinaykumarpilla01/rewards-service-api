package com.rewards.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI/Swagger 3.0 Configuration
 * <p>
 * This configuration class provides API documentation using Springdoc OpenAPI.
 * The API documentation is automatically generated and accessible at:
 * - Swagger UI: http://localhost:8080/swagger-ui.html
 * - OpenAPI JSON: http://localhost:8080/v3/api-docs
 * - ReDoc: http://localhost:8080/redoc.html
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Rewards Service API")
                        .version("1.0.0")
                        .description("A comprehensive REST API for managing and calculating customer reward points. " +
                                "This service calculates rewards based on customer purchase transactions " +
                                "and provides detailed reward information organized by month.")
                        .termsOfService("http://swagger.io/terms/")
                        .contact(new Contact()
                                .name("Rewards Service Team")
                                .url("https://github.com/yourusername/rewards-service-api")
                                .email("support@rewardsservice.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
