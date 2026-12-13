package vn.edu.hcmute.day9.example2.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(name = "uk_ex2_username", columnNames = "username"),
        @UniqueConstraint(name = "uk_ex2_email", columnNames = "email")
})
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 50) private String username;
    @Column(nullable = false, length = 150) private String email;
    @Column(nullable = false, length = 100) private String password;
    @Column(name = "full_name", nullable = false, length = 150) private String fullName;
    @Column(length = 500) private String images;
    @Column(nullable = false) private boolean enabled = true;
    @Column(nullable = false) private LocalDateTime createdAt = LocalDateTime.now();
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "role_id", nullable = false) private Role role;

    public User() { }
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getImages() { return images; }
    public void setImages(String images) { this.images = images; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}
