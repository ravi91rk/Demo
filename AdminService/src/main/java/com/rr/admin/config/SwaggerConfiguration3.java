package com.rr.admin.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.security.SecuritySchemes;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;

@Configuration
@OpenAPIDefinition(info = @Info(title = "REST API", description = "The REST API for ADMIN Applications.", version = "0.0.1", contact = @Contact(name = "Ravi Ranjan"), license = @io.swagger.v3.oas.annotations.info.License(name = "Apache License Version 2.0", url = "https://www.apache.org/licenses/LICENSE-2.0")))
@SecuritySchemes({

		@SecurityScheme(name = "Bearer Authentication", type = SecuritySchemeType.HTTP, scheme = "bearer", bearerFormat = "JWT") })
public class SwaggerConfiguration3 {

	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI()
				.info(new io.swagger.v3.oas.models.info.Info().title("REST API")
						.description("The REST API for Admin Applications.").version("0.0.1")
						.license(new License().name("Apache License Version 2.0")
								.url("https://www.apache.org/licenses/LICENSE-2.0")))
				.addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"));
	}
}
