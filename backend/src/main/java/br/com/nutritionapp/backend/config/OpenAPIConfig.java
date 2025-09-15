package br.com.nutritionapp.backend.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API - Plataforma de Desafios de Emagrecimento")
                        .version("1.0.0")
                        .description("Documentação da API REST da plataforma de desafios com gamificação, chat e smartband.")
                        .contact(new Contact()
                                .name("Seu Nome")
                                .email("seuemail@exemplo.com")
                        )
                );
    }
}