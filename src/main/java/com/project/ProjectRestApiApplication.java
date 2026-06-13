package com.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Próba uruchomienia aplikacji za pomocą klasy ProjectRestApiApplication może zakończyć się błędem, jeżeli
// ta klasa nie będzie na najwyższym poziom w strukturze pakietów. Spring podczas inicjalizacji poszukuje
// adnotacji w pakiecie klasy uruchomieniowej oraz wszystkich jego podpakietach.
@SpringBootApplication
public class ProjectRestApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjectRestApiApplication.class, args);
	}

}
