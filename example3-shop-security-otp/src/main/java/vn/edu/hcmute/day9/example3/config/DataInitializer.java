package vn.edu.hcmute.day9.example3.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import vn.edu.hcmute.day9.example3.domain.*;
import vn.edu.hcmute.day9.example3.repository.*;
import java.math.BigDecimal;

@Configuration
public class DataInitializer {
    @Bean CommandLineRunner seed(RoleRepository roles, UserRepository users, ProductRepository products, PasswordEncoder encoder) {
        return args -> {
            Role adminRole = roles.findByName("ROLE_ADMIN").orElseGet(() -> roles.save(new Role("ROLE_ADMIN")));
            Role userRole = roles.findByName("ROLE_USER").orElseGet(() -> roles.save(new Role("ROLE_USER")));
            User admin = users.findByUsernameIgnoreCase("admin").orElseGet(() -> users.save(new User("admin", "admin@example.test", encoder.encode("Admin@123"), "Quản trị viên", adminRole, true)));
            User user = users.findByUsernameIgnoreCase("user01").orElseGet(() -> users.save(new User("user01", "user01@example.test", encoder.encode("User@123"), "Nguyễn Minh Anh", userRole, true)));
            if (products.count() == 0) {
                Product p1 = new Product(); p1.setName("Thức ăn hạt cho mèo trưởng thành"); p1.setDescription("Công thức dinh dưỡng cân bằng, phù hợp cho bữa ăn hằng ngày."); p1.setPrice(new BigDecimal("285000")); p1.setUser(admin); products.save(p1);
                Product p2 = new Product(); p2.setName("Vòng cổ êm dịu cho chó"); p2.setDescription("Chất liệu mềm nhẹ, có thể điều chỉnh để bé luôn thoải mái."); p2.setPrice(new BigDecimal("159000")); p2.setUser(user); products.save(p2);
            }
        };
    }
}
