package com.kashif.ecommerce.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI getOpenApi(){
        return new OpenAPI().info(
                new Info().title("Dream Shop")
                        .description("Shop all your needs at one place")
        )
        .servers(List.of(
                new Server().url("http://localhost:8080").description("local server"),
                new Server().url("http://localhost:8081").description("live server")
        ))
        .tags(List.of(
                new Tag().name("auth-controller"),
                new Tag().name("userDetails"),
                new Tag().name("category-controller")
        ));
    }
}
