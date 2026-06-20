package tn.isetmed.cleantext;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import tn.isetmed.cleantext.entity.User;              // ← adapt package if different
import tn.isetmed.cleantext.entity.Role;              // ← adapt package / name if different
import tn.isetmed.cleantext.repository.UserRepository; // ← adapt package if different

@SpringBootApplication
public class CleanTextApplication {

	public static void main(String[] args) {
		SpringApplication.run(CleanTextApplication.class, args);
	}

	// Admin par default
	@Bean
	CommandLineRunner initAdmin(UserRepository userRepository,
								PasswordEncoder passwordEncoder) {
		return args -> {
			String adminUsername = "admin";
			String adminPassword = "admin123";

			// check if admin already exists
			if (userRepository.findByUsername(adminUsername).isEmpty()) {
				User admin = new User();
				admin.setUsername(adminUsername);
				admin.setPassword(passwordEncoder.encode(adminPassword));

				//  choose the right enum value here according to your project:
				// ADMIN
				admin.setRole(Role.ADMIN);

				userRepository.save(admin);
				System.out.println(">>> ADMIN CREATED: username=admin, password=" + adminPassword);
			} else {
				System.out.println(">>> ADMIN ALREADY EXISTS");
			}
		};
	}
}
