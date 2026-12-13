package vn.edu.hcmute.day9.example3.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.edu.hcmute.day9.example3.domain.OtpToken;
import vn.edu.hcmute.day9.example3.repository.OtpTokenRepository;
import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class OtpService {
    public static final String REGISTER = "REGISTER", RESET = "RESET";
    private final OtpTokenRepository tokens; private final PasswordEncoder encoder; private final EmailSender emailSender;
    @Value("${app.otp.expiry-minutes:5}") private long expiryMinutes;
    @Value("${app.otp.max-attempts:5}") private int maxAttempts;
    private final SecureRandom random = new SecureRandom();
    public OtpService(OtpTokenRepository tokens, PasswordEncoder encoder, EmailSender emailSender) { this.tokens=tokens; this.encoder=encoder; this.emailSender=emailSender; }
    @Transactional public void issue(String email, String type) {
        tokens.deleteByEmailAndType(email, type);
        String code = String.format("%06d", random.nextInt(1_000_000));
        tokens.save(new OtpToken(email, type, encoder.encode(code), LocalDateTime.now().plusMinutes(expiryMinutes)));
        emailSender.sendOtp(email, code, type.equals(REGISTER) ? "đăng ký tài khoản" : "đặt lại mật khẩu");
    }
    @Transactional public boolean verify(String email, String type, String code) {
        OtpToken token = tokens.findTopByEmailAndTypeAndUsedFalseOrderByCreatedAtDesc(email, type).orElse(null);
        if (token == null || token.getExpiresAt().isBefore(LocalDateTime.now()) || token.getAttempts() >= maxAttempts) return false;
        if (!encoder.matches(code == null ? "" : code.trim(), token.getCodeHash())) { token.incrementAttempts(); return false; }
        token.setUsed(true); return true;
    }
}
