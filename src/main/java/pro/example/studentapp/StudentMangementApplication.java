package pro.example.studentapp;

import pro.example.studentapp.entity.User;
	import pro.example.studentapp.repository.UserRepository;
	import org.springframework.boot.CommandLineRunner;
	import org.springframework.boot.SpringApplication;
	import org.springframework.boot.autoconfigure.SpringBootApplication;
	import org.springframework.context.annotation.Bean;

	import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
	import org.springframework.security.crypto.password.PasswordEncoder;

	@SpringBootApplication
	public class StudentMangementApplication {
	    public static void main(String[] args) {
	        SpringApplication.run( StudentMangementApplication.class, args);
	    }

	    // Password encoder bean used by security config
	    @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }

	    // Create default admin user if not exists
	    @Bean
	    public CommandLineRunner dataLoader(UserRepository userRepo, PasswordEncoder encoder) {
	        return args -> {
	            if (userRepo.findByUsername("admin").isEmpty()) {
	                User admin = new User();
	                admin.setUsername("admin");
	                admin.setPassword(encoder.encode("admin123"));
	                admin.setRole("ROLE_ADMIN");
	                userRepo.save(admin);
	            }
	            if (userRepo.findByUsername("user").isEmpty()) {
	                User user = new User();
	                user.setUsername("user");
	                user.setPassword(encoder.encode("user123"));
	                user.setRole("ROLE_USER");
	                userRepo.save(user);
	            }
	        };
	    }
	}


