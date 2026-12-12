package com.julian.backend_finanzas_personales;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class BackendFinanzasPersonalesApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendFinanzasPersonalesApplication.class, args);
	}

}
