package com.meli.orders.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Configuration class for OpenAPI/Swagger documentation.
 * Provides API metadata and server information.
 */
@Configuration
public class OpenApiConfig {

    /**
     * Configures the OpenAPI specification for the Order Management API.
     * @return OpenAPI instance with API information and servers
     */
    @Bean
    public OpenAPI orderManagementOpenAPI() {
        Server devServer = new Server();
        devServer.setUrl("http://localhost:8080");
        devServer.setDescription("Development server");

        Server testServer = new Server();
        testServer.setUrl("http://localhost:8081");
        testServer.setDescription("Test server");

        Server prodServer = new Server();
        prodServer.setUrl("https://api.meli.com");
        prodServer.setDescription("Production server");

        Contact contact = new Contact();
        contact.setEmail("support@meli.com");
        contact.setName("MELI Support Team");

        Info info = new Info()
                .title("Order Management API")
                .version("1.0.0")
                .contact(contact)
                .description("RESTful API for managing orders in MELI's e-commerce platform. " +
                        "Provides CRUD operations for order creation, retrieval, update, and deletion.");

        return new OpenAPI()
                .info(info)
                .servers(List.of(devServer, testServer, prodServer));
    }
}