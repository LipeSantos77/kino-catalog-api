package com.luizfilipe.kino.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI kinoOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Kino API")
                        .description("API do sistema de catálogo de cinema Kino")
                        .version("1.0.0"));
    }
}