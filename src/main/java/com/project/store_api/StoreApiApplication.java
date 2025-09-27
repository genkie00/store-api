package com.project.store_api;

import com.project.store_api.entity.User;
import com.project.store_api.enums.Role;
import com.project.store_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


@SpringBootApplication
public class StoreApiApplication implements CommandLineRunner{

	@Autowired
	private UserRepository userRepository;

	public static void main(String[] args) {
		SpringApplication.run(StoreApiApplication.class, args);
	}

	/**
	 * Inserts admin user at application startup.
	 *
	 * @param args
	 */
	public void run(String... args) {
		userRepository.findByRole(Role.ADMIN).orElseGet( () -> {
					User user = new User();
					user.setEmail("admin@email.com");
					user.setName("admin");
					user.setPassword(new BCryptPasswordEncoder().encode("admin"));
					user.setPhoneNumber("09005522113");
					user.setRole(Role.ADMIN);
					return userRepository.save(user);
		});
	}
}
