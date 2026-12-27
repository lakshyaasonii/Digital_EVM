package com.example.digital_evm.Config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI digitalEvmOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Digital_EVM APIs")
                        .description("Developed By LAKSHYA SONI"))
                .tags(List.of(
                        new Tag().name("Gemini API key"),
                        new Tag().name("Unauthenticated APIs"),
                        new Tag().name("Authenticated APIs for voters"),
                        new Tag().name("Admin APIs")
                ))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080/Digital_EVM")
                                .description("Local")
                ))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                .components(new Components()
                        .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }
}
