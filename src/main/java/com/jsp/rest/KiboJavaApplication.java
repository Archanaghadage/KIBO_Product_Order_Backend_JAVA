package com.jsp.rest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KiboJavaApplication {

	public static void main(String[] args) {
		SpringApplication.run(KiboJavaApplication.class, args);
		System.err.println("Hello KIBO");
	}

	
}
