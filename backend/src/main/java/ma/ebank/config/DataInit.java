package ma.ebank.config;

import ma.ebank.domain.User;
import ma.ebank.domain.enums.Role;
import ma.ebank.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInit {

    @Bean
    CommandLineRunner initUsers(UserRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (!repo.existsByLogin("agent")) {
                repo.save(new User("agent", encoder.encode("agent1234"), Role.AGENT_GUICHET));
            }
            if (!repo.existsByLogin("client")) {
                repo.save(new User("client", encoder.encode("client1234"), Role.CLIENT));
            }
        };
    }
}
