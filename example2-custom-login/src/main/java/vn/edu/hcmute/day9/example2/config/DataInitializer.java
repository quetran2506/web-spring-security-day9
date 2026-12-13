package vn.edu.hcmute.day9.example2.config;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import vn.edu.hcmute.day9.example2.domain.Role;
import vn.edu.hcmute.day9.example2.domain.User;
import vn.edu.hcmute.day9.example2.repository.RoleRepository;
import vn.edu.hcmute.day9.example2.repository.UserRepository;

@Configuration
public class DataInitializer {
    @Bean ApplicationRunner seed(RoleRepository roles, UserRepository users, PasswordEncoder encoder) {
        return args -> {
            Role admin = roles.findByName("ROLE_ADMIN").orElseGet(() -> roles.save(new Role("ROLE_ADMIN")));
            Role user = roles.findByName("ROLE_USER").orElseGet(() -> roles.save(new Role("ROLE_USER")));
            create(users, encoder, "admin01", "admin01@example.test", "Admin@123", "Quản trị viên", "/images/admin.svg", admin);
            create(users, encoder, "user01", "user01@example.test", "User@123", "Người dùng mẫu", "/images/user.svg", user);
        };
    }
    private void create(UserRepository users, PasswordEncoder encoder, String username, String email, String raw,
                        String fullName, String image, Role role) {
        if (users.existsByUsernameIgnoreCase(username) || users.existsByEmailIgnoreCase(email)) return;
        User user = new User(); user.setUsername(username); user.setEmail(email);
        user.setPassword(encoder.encode(raw)); user.setFullName(fullName); user.setImages(image);
        user.setEnabled(true); user.setRole(role); users.save(user);
    }
}
