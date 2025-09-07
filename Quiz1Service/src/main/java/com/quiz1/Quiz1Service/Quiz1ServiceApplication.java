package com.quiz1.Quiz1Service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class Quiz1ServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(Quiz1ServiceApplication.class, args);
	}

}
