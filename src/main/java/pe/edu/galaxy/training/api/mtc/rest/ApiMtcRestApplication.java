package pe.edu.galaxy.training.api.mtc.rest;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class ApiMtcRestApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiMtcRestApplication.class, args);
	}

	@Bean
	public CommandLineRunner generarHashes() {
		return args -> {
			BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
			System.out.println("=== HASHES BCRYPT ===");
			System.out.println("admin123    : " + encoder.encode("admin123"));
			System.out.println("consulta123 : " + encoder.encode("consulta123"));
			System.out.println("====================");
		};
	}

}
