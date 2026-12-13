package vn.edu.hcmute.day9.example3.dto;

import java.time.LocalDateTime;

public class UserDTO {
    private Long id; private String username; private String email; private String fullName;
    private String imageUrl; private String roleName; private boolean enabled; private long productCount; private LocalDateTime createdAt;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getUsername(){return username;} public void setUsername(String v){username=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
    public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;}
    public String getRoleName(){return roleName;} public void setRoleName(String v){roleName=v;}
    public boolean isEnabled(){return enabled;} public void setEnabled(boolean v){enabled=v;}
    public long getProductCount(){return productCount;} public void setProductCount(long v){productCount=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;}
}
