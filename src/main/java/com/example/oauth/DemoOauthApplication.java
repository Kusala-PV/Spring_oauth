package com.example.oauth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@SpringBootApplication
@EnableWebSecurity
public class DemoOauthApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoOauthApplication.class, args);
	}

}
