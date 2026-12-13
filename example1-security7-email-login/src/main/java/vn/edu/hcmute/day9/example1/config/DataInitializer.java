package vn.edu.hcmute.day9.example1.config;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import vn.edu.hcmute.day9.example1.domain.Role;
import vn.edu.hcmute.day9.example1.domain.User;
import vn.edu.hcmute.day9.example1.repository.RoleRepository;
import vn.edu.hcmute.day9.example1.repository.UserRepository;

@Configuration
public class DataInitializer {
    @Bean
    ApplicationRunner seedExample1(RoleRepository roles, UserRepository users, PasswordEncoder encoder) {
        return args -> {
            Role admin = roles.findByName("ROLE_ADMIN").orElseGet(() -> roles.save(new Role("ROLE_ADMIN")));
            Role user = roles.findByName("ROLE_USER").orElseGet(() -> roles.save(new Role("ROLE_USER")));
            createIfMissing(users, encoder, "admin@example.test", "Admin@123", "Quản trị viên", "/images/admin.svg", admin);
            createIfMissing(users, encoder, "user@example.test", "User@123", "Người dùng mẫu", "/images/user.svg", user);
        };
    }

    private void createIfMissing(UserRepository users, PasswordEncoder encoder, String email, String password,
                                 String fullName, String image, Role role) {
        if (users.existsByEmailIgnoreCase(email)) return;
        User user = new User();
        user.setEmail(email);
        user.setPassword(encoder.encode(password));
        user.setFullName(fullName);
        user.setImageUrl(image);
        user.setEnabled(true);
        user.setRole(role);
        users.save(user);
    }
}
