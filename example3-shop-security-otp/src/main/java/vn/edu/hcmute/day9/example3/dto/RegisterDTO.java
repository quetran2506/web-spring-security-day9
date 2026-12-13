package vn.edu.hcmute.day9.example3.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegisterDTO {
    @NotBlank @Size(min=3,max=50) private String username;
    @NotBlank @Email @Size(max=150) private String email;
    @NotBlank @Size(min=8,max=72) private String password;
    @NotBlank @Size(min=8,max=72) private String confirmPassword;
    @NotBlank @Size(max=150) private String fullName;
    public String getUsername(){return username;} public void setUsername(String v){username=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
    public String getConfirmPassword(){return confirmPassword;} public void setConfirmPassword(String v){confirmPassword=v;}
    public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
}
