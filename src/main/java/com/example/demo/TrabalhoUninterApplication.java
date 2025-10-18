package com.example.demo;

import com.example.demo.entities.Tarefa;
import com.example.demo.repository.TarefaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class TrabalhoUninterApplication {

	public static void main(String[] args) {
		SpringApplication.run(TrabalhoUninterApplication.class, args);
	}
}
