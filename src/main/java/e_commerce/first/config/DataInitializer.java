package e_commerce.first.config;

import e_commerce.first.model.User;
import e_commerce.first.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import e_commerce.first.model.enums.Role;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${app.admin.username}")
    private String adminUsername;

    @Value("${app.admin.password}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        if (userRepository.findByUserName(adminUsername).isEmpty()) {
            User admin = new User();
            admin.setUserName(adminUsername);
            admin.setPassword(passwordEncoder.encode(adminPassword));
            admin.setRole(Role.ADMIN);
            admin.setEmail("seymur.abdullayev.ih@gmail.com");
            admin.setPhone("+994506672119");
            admin.setFirstName("seymur");
            admin.setLastName("abdullayev");
            userRepository.save(admin);
            System.out.println("✅ Admin yaradıldı!");
        }
    }
}
