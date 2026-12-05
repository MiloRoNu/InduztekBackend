package com.example.Induztek;

import java.util.TimeZone;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.Induztek.config.EnvConfig;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class InduztekApplication {

	@PostConstruct
  public void init() {
    TimeZone.setDefault(TimeZone.getTimeZone("America/Santiago"));
  }
	public static void main(String[] args) {
		EnvConfig.loadEnv();
		SpringApplication.run(InduztekApplication.class, args);
	}

}
