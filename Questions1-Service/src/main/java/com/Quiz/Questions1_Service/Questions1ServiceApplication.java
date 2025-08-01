package com.Quiz.Questions1_Service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.Quiz")
@EntityScan(basePackages = "com.Quiz.model") 
@EnableJpaRepositories(basePackages = "com.Quiz.DAO")

public class Questions1ServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(Questions1ServiceApplication.class, args);
	}

}
