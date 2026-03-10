package org.SpringDemo.configuration;

import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
        public OpenAPI employeeOpenAPI() {
            return new OpenAPI()
                    .info(new Info()
                            .title("Employee Management API")
                            .description("APIs for Employee CRUD Operations")
                            .version("1.0"));
        }
    }

