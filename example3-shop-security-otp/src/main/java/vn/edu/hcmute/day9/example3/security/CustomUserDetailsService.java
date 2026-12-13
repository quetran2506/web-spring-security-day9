package vn.edu.hcmute.day9.example3.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import vn.edu.hcmute.day9.example3.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository users;
    public CustomUserDetailsService(UserRepository users) { this.users = users; }
    @Override public UserDetails loadUserByUsername(String value) throws UsernameNotFoundException {
        return users.findByUsernameIgnoreCase(value).or(() -> users.findByEmailIgnoreCase(value))
                .map(CustomUserDetails::new).orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy tài khoản"));
    }
}
