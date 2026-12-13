package vn.edu.hcmute.day9.example3.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.hcmute.day9.example3.domain.Role;
import vn.edu.hcmute.day9.example3.domain.User;
import vn.edu.hcmute.day9.example3.dto.RegisterDTO;
import vn.edu.hcmute.day9.example3.repository.RoleRepository;
import vn.edu.hcmute.day9.example3.repository.UserRepository;
import java.util.Locale;

@Service
public class AccountService {
    private final UserRepository users; private final RoleRepository roles; private final PasswordEncoder encoder; private final OtpService otp;
    public AccountService(UserRepository users, RoleRepository roles, PasswordEncoder encoder, OtpService otp) { this.users=users;this.roles=roles;this.encoder=encoder;this.otp=otp; }
    @Transactional public String register(RegisterDTO dto) {
        String username=dto.getUsername().trim(), email=dto.getEmail().trim().toLowerCase(Locale.ROOT);
        if (users.existsByUsernameIgnoreCase(username)) throw new IllegalArgumentException("Tên đăng nhập đã được sử dụng.");
        if (users.existsByEmailIgnoreCase(email)) throw new IllegalArgumentException("Email đã được đăng ký.");
        Role userRole=roles.findByName("ROLE_USER").orElseThrow();
        users.save(new User(username,email,encoder.encode(dto.getPassword()),dto.getFullName().trim(),userRole,false));
        otp.issue(email,OtpService.REGISTER); return email;
    }
    @Transactional public boolean verifyRegistration(String email,String code) {
        if (!otp.verify(email,OtpService.REGISTER,code)) return false;
        User user=users.findByEmailIgnoreCase(email).orElse(null); if (user == null) return false;
        user.setEnabled(true); return true;
    }
    public void resendRegistrationOtp(String email) {
        User user=users.findByEmailIgnoreCase(email).orElseThrow(() -> new IllegalArgumentException("Không tìm thấy tài khoản."));
        if (user.isEnabled()) throw new IllegalArgumentException("Tài khoản đã được xác nhận.");
        otp.issue(email,OtpService.REGISTER);
    }
    public void sendResetOtp(String email) {
        User user=users.findByEmailIgnoreCase(email.trim()).orElseThrow(() -> new IllegalArgumentException("Email chưa có tài khoản."));
        if (!user.isEnabled()) throw new IllegalArgumentException("Tài khoản chưa xác nhận email.");
        otp.issue(user.getEmail(),OtpService.RESET);
    }
    public boolean verifyResetOtp(String email,String code) { return otp.verify(email.trim(),OtpService.RESET,code); }
    @Transactional public void resetPassword(String email,String password) {
        User user=users.findByEmailIgnoreCase(email).orElseThrow(() -> new IllegalArgumentException("Không tìm thấy tài khoản."));
        user.setPassword(encoder.encode(password));
    }
}
