package vn.edu.hcmute.day9.example2.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import vn.edu.hcmute.day9.example2.dto.UserDTO;
import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {
    private final UserDTO profile;
    private final String password;
    private final List<GrantedAuthority> authorities;
    public CustomUserDetails(UserDTO profile, String password) {
        this.profile = profile;
        this.password = password;
        this.authorities = List.of(new SimpleGrantedAuthority(profile.getRoleName()));
    }
    public UserDTO getProfile() { return profile; }
    @Override public Collection<? extends GrantedAuthority> getAuthorities() { return authorities; }
    @Override public String getPassword() { return password; }
    @Override public String getUsername() { return profile.getUsername(); }
    @Override public boolean isEnabled() { return profile.isEnabled(); }
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
}
