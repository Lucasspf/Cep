package com.CEP.demo;

import com.CEP.demo.service.CepService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);


	}
	@Bean
	CommandLineRunner run(CepService conversorCep) {
		return args -> {
			var cep = conversorCep.obterCep("01001000");
			System.out.println("\n--- Dados do CEP ---");
			System.out.println(cep);

		};
	}

}
