package com.luizfilipe.kino.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {

    @Value("${tmdb.api.key}")
    private String tmdbApiKey;

    @Value("${tmdb.api.base-url}")
    private String tmdbBaseUrl;

    // Disponibiliza o RestTemplate pra toda a aplicação
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}