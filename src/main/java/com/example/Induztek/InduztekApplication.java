package com.example.Induztek;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.Induztek.config.EnvConfig;

@SpringBootApplication
public class InduztekApplication {

	public static void main(String[] args) {
		EnvConfig.loadEnv();
		SpringApplication.run(InduztekApplication.class, args);
	}

}
