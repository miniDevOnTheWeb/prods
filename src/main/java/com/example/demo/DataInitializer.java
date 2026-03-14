package com.example.demo;

import com.example.demo.dto.RegisterRequest;
import com.example.demo.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
	private final UserService userService;

	public DataInitializer(UserService userService) {
		this.userService = userService;
	}

	@Override
  public void run(String... args) throws Exception {
	System.out.println("DataInitializer ejecutado: puedes agregar lógica de inicialización aquí.");

		if (!userService.existsByUsername("admin")) {
			RegisterRequest request = new RegisterRequest();
			request.setUsername("admin");
			request.setEmail("admin@gmail.com");
			request.setPassword("admin123");

			userService.saveAdmin(request);
			System.out.println("Usuario 'admin' creado exitosamente.");
		}
		else {
			System.out.println("El usuario 'admin' ya existe. No se creará un nuevo usuario.");
		}
  }
}
