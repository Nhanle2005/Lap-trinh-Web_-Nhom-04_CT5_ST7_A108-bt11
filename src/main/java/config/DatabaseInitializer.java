package config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import entity.UserInfo;
import repository.UserInfoRepository;

@Configuration
public class DatabaseInitializer {

    @Bean
    CommandLineRunner init(UserInfoRepository repo, PasswordEncoder encoder) {
        return args -> {
            if (repo.findByUsername("nhan").isEmpty()) {
                repo.save(UserInfo.builder().username("nhan").password(encoder.encode("123")).role("ROLE_ADMIN").build());
            }
            if (repo.findByUsername("user").isEmpty()) {
                repo.save(UserInfo.builder().username("user").password(encoder.encode("123")).role("ROLE_USER").build());
            }
        };
    }
}
