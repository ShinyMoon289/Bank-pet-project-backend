package com.example.kursachback2025.Utils;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@EnableWebMvc
public class WebConfig implements WebMvcConfigurer {

	@Override
	public void addCorsMappings(CorsRegistry registry) {
		registry.addMapping("/**").allowedOrigins("http://localhost:8000");
		registry.addMapping("/auth/**").allowedOrigins("http://localhost:8000");
		registry.addMapping("/users/**").allowedOrigins("http://localhost:8000");
		registry.addMapping("/users/login/**").allowedOrigins("http://localhost:8000");
	}
}
