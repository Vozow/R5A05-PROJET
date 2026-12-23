package fr.ilyas.baskip.config;

import fr.ilyas.baskip.model.AppUser;
import fr.ilyas.baskip.model.UserRole;
import fr.ilyas.baskip.repository.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initUsers(AppUserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            createIfAbsent(userRepository, passwordEncoder, "admin", "admin", UserRole.ADMIN);
            createIfAbsent(userRepository, passwordEncoder, "user", "user", UserRole.USER);
        };
    }

    private void createIfAbsent(AppUserRepository repo, PasswordEncoder encoder,
                                String username, String rawPassword, UserRole role) {
        if (repo.findByUsername(username) == null) {
            repo.save(new AppUser(null, username, encoder.encode(rawPassword), role));
        }
    }
}
