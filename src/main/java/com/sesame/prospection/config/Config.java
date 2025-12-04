package com.sesame.prospection.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class Config{
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // Autorise toutes les routes
                        .allowedOrigins("*") // Autorise toutes les origines (tout le monde)
                        .allowedMethods("*") // Autorise toutes les méthodes HTTP
                        .allowedHeaders("*") // Autorise tous les headers
                        .allowCredentials(false); // Désactiver les credentials (cookies, authentification)
            }
        };
    }
}
