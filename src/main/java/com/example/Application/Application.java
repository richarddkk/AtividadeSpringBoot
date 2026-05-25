package com.example.Application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
	@GetMapping("/hello")
	public String hello(@RequestParam(value = "name", defaultValue = "Dev") String name) {
		return String.format("Olá, %s! Bem-vindo ao Spring Boot.", name);
	}


	@GetMapping("/somar")
	public String somar(@RequestParam(value = "a", defaultValue = "0") int a,
	                    @RequestParam(value = "b", defaultValue = "0") int b) {
		int resultado = a + b;
		return String.format("A soma de %d + %d é igual a: %d", a, b, resultado);
	}

	@GetMapping("/status")
	public String status() {
		return "A aplicação está rodando perfeitamente!";
	}
}