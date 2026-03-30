package com.greatlearning.library.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI libraryApi() {
		return new OpenAPI().info(new Info().title("Library API").description("Library API reference for developers")
				.termsOfService("http://testLibrary.com")
				.contact(new Contact().name("Library API").url("http://testLibrary.com")
						.email("testLibrary@gmail.com"))
				.license(new License().name("Library License").url("http://testLibrary.com")).version("1.0"));
	}
}
