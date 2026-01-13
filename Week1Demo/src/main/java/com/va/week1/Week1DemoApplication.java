package com.va.week1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Week1DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(Week1DemoApplication.class, args);
		
        System.out.println("Spring Boot MVC JPA app is ready...");
	}

}
