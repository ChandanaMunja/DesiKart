package com.chandana.Desikart.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "DesiKart Food Delivery API",
                version = "1.0",
                description = "REST APIs for DesiKart Food Delivery Application",
                contact = @Contact(
                        name = "Chandana",
                        email = "munjachandana@gmail.com"
                )
        )
)
public class SwaggerConfig {

}