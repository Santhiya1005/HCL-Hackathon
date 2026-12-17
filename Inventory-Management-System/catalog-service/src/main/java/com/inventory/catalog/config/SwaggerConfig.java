
package com.inventory.catalog.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI catalogAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Inventory Catalog Service API")
                        .description("REST APIs for managing Products, Categories and Suppliers")
                        .version("1.0.0"));
    }
}
//http://localhost:8080/swagger-ui/index.html
