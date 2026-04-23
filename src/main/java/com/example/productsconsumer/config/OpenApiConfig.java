package com.example.productsconsumer.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Products Consumer API")
                        .version("1.0")
                        .description("API for consuming products from dummyjson.com")
                        .contact(new Contact()
                                .name("API Support")
                                .email("support@example.com")));
    }
}