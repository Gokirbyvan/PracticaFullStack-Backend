package com.practicafullstack.backend;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.practicafullstack.backend.videojuegos.Videojuego;

@SpringBootApplication
public class BackendApplication {

	public static void main(String[] args) {

		Videojuego ocarina = new Videojuego(
				1L,
				"The legend of Zelda Ocarina of Time",
				"metroidvania",
				LocalDate.of(1998, 11, 21));

		SpringApplication.run(BackendApplication.class, args);

		System.out.println("El videojuego es");
		System.out.println(ocarina.getTitulo());
		System.out.println(ocarina.getGenero());
		ocarina.setGenero("Aventura");
		System.out.println(ocarina.getTitulo());
		System.out.println(ocarina.getGenero());

	}

}
