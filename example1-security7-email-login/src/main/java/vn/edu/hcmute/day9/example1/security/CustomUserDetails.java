package vn.edu.hcmute.day9.example1.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import vn.edu.hcmute.day9.example1.dto.UserProfile;
import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {
    private final UserProfile profile;
    private final String password;
    private final List<GrantedAuthority> authorities;

    public CustomUserDetails(UserProfile profile, String password) {
        this.profile = profile;
        this.password = password;
        this.authorities = List.of(new SimpleGrantedAuthority(profile.getRoleName()));
    }

    public UserProfile getProfile() { return profile; }
    @Override public Collection<? extends GrantedAuthority> getAuthorities() { return authorities; }
    @Override public String getPassword() { return password; }
    @Override public String getUsername() { return profile.getEmail(); }
    @Override public boolean isEnabled() { return profile.isEnabled(); }
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
}
