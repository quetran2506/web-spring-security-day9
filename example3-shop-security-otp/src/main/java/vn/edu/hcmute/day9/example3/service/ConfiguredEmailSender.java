package vn.edu.hcmute.day9.example3.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class ConfiguredEmailSender implements EmailSender {
    private static final Logger log = LoggerFactory.getLogger(ConfiguredEmailSender.class);
    private final JavaMailSender mailSender;
    @Value("${app.email.mode:console}") private String mode;
    @Value("${app.email.from:noreply@mewshop.local}") private String from;
    public ConfiguredEmailSender(JavaMailSender mailSender) { this.mailSender = mailSender; }
    @Override public void sendOtp(String email, String code, String purpose) {
        if ("smtp".equalsIgnoreCase(mode)) {
            SimpleMailMessage message = new SimpleMailMessage(); message.setFrom(from); message.setTo(email);
            message.setSubject("MewShop - mã xác thực");
            message.setText("Mã OTP cho thao tác " + purpose + " của bạn là: " + code + ". Mã có hiệu lực 5 phút.");
            mailSender.send(message);
        } else {
            log.info("[LOCAL OTP] recipient={} purpose={} code={}", email, purpose, code);
        }
    }
}
