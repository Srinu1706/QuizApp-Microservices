package com.Quiz.Quiz_Service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
@EnableFeignClients(basePackages = "com.Quiz.feign") 
@SpringBootApplication(scanBasePackages = "com.Quiz")
@EntityScan(basePackages = "com.Quiz.model") 
@EnableJpaRepositories(basePackages = "com.Quiz.DAO")
public class QuizServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(QuizServiceApplication.class, args);
	}

}
