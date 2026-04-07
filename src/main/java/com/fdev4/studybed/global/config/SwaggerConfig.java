package com.fdev4.studybed.global.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

/**
 * Swagger 설정
 */
@Configuration
@Profile("local | dev")
@OpenAPIDefinition(servers = {
        @Server(url = "http://localhost:8080", description = "CAS 로컬서버")
})
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {

        String securitySchemeName = "BearerAuth";

        return new OpenAPI()
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                .components(new Components().addSecuritySchemes(securitySchemeName,
                        new SecurityScheme().name(securitySchemeName).type(SecurityScheme.Type.HTTP).scheme("bearer")
                                .bearerFormat("JST")))
                .info(new Info().title("studybed api swagger").description("studybed-application-java")
                        .version("0.0.1-SNAPSHOT"));
    }
}
