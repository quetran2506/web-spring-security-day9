package vn.edu.hcmute.day9.example3.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(name = "uk_day9_username", columnNames = "username"),
        @UniqueConstraint(name = "uk_day9_email", columnNames = "email")})
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 50) private String username;
    @Column(nullable = false, length = 150) private String email;
    @Column(nullable = false, length = 100) private String password;
    @Column(name = "full_name", nullable = false, length = 150) private String fullName;
    @Column(length = 500) private String imageUrl;
    @Column(nullable = false) private boolean enabled;
    @Column(nullable = false) private LocalDateTime createdAt = LocalDateTime.now();
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "role_id", nullable = false) private Role role;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Product> products = new ArrayList<>();

    public User() { }
    public User(String username, String email, String password, String fullName, Role role, boolean enabled) {
        this.username=username; this.email=email; this.password=password; this.fullName=fullName; this.role=role; this.enabled=enabled;
    }
    public Long getId(){return id;} public String getUsername(){return username;} public void setUsername(String v){username=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
    public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
    public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
    public boolean isEnabled(){return enabled;} public void setEnabled(boolean v){enabled=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public Role getRole(){return role;} public void setRole(Role v){role=v;}
    public List<Product> getProducts(){return products;}
}
