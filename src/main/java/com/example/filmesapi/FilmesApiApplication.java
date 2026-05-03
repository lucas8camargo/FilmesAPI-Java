package com.example.filmesapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicação Spring Boot.
 * Equivalente ao Program.cs do ASP.NET Core.
 */
@SpringBootApplication
public class FilmesApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(FilmesApiApplication.class, args);
    }
}
