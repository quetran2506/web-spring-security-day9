package vn.edu.hcmute.day9.example3.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserFormDTO {
    private Long id;
    @NotBlank @Size(min=3,max=50) private String username;
    @NotBlank @Email @Size(max=150) private String email;
    @NotBlank @Size(max=150) private String fullName;
    private String password;
    private String roleName="ROLE_USER";
    private boolean enabled=true;
    public Long getId(){return id;} public void setId(Long v){id=v;}
    public String getUsername(){return username;} public void setUsername(String v){username=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
    public String getRoleName(){return roleName;} public void setRoleName(String v){roleName=v;}
    public boolean isEnabled(){return enabled;} public void setEnabled(boolean v){enabled=v;}
}
