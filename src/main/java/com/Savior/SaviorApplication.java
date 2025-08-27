package com.Savior;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SaviorApplication {

	public static void main(String[] args) {
		SpringApplication.run(SaviorApplication.class, args);
	}
	@Bean
	public ModelMapper getModelMappper(){
		return new ModelMapper();
	}

}
