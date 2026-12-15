package com.EnRenta_Back.configuration;
import com.EnRenta_Back.entity.Role;
import com.EnRenta_Back.entity.User;
import com.EnRenta_Back.repository.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final IUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        String adminEmail = "admin@rentacar.com";

        if (!userRepository.existsByEmail(adminEmail)) {
            User admin = new User();
            admin.setFirstName("Admin");
            admin.setLastName("Sistema");
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode("Admin1234!"));
            admin.setRole(Role.ADMIN);

            userRepository.save(admin);
            System.out.println("Usuario ADMIN creado: " + adminEmail + " / Admin1234!");
        }
    }
}