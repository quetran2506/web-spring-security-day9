package vn.edu.hcmute.day9.example3.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "otp_tokens", indexes = @Index(columnList = "email, type"))
public class OtpToken {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 150) private String email;
    @Column(nullable = false, length = 20) private String type;
    @Column(nullable = false, length = 100) private String codeHash;
    @Column(nullable = false) private LocalDateTime expiresAt;
    @Column(nullable = false) private int attempts;
    @Column(nullable = false) private boolean used;
    @Column(nullable = false) private LocalDateTime createdAt = LocalDateTime.now();
    protected OtpToken() { }
    public OtpToken(String email,String type,String codeHash,LocalDateTime expiresAt){this.email=email;this.type=type;this.codeHash=codeHash;this.expiresAt=expiresAt;}
    public Long getId(){return id;} public String getEmail(){return email;} public String getType(){return type;}
    public String getCodeHash(){return codeHash;} public LocalDateTime getExpiresAt(){return expiresAt;}
    public int getAttempts(){return attempts;} public void incrementAttempts(){attempts++;}
    public boolean isUsed(){return used;} public void setUsed(boolean v){used=v;}
}
