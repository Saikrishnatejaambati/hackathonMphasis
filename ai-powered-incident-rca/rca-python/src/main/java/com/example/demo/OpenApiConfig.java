package com.example.demo;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI rcaOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("RCA API")
                        .description("API for root cause analysis requests")
                        .version("v1"));
    }
}
