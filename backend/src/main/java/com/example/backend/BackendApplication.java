package com.example.backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendApplication.class, args);
		
		System.out.println("backend is running");
		int sum = 10 + 20;
		System.out.println("The sum of 10 and 20 is: " + sum);
	}

}
