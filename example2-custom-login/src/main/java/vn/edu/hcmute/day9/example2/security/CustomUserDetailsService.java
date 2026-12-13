package vn.edu.hcmute.day9.example2.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import vn.edu.hcmute.day9.example2.mapper.UserMapper;
import vn.edu.hcmute.day9.example2.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository users;
    private final UserMapper mapper;
    public CustomUserDetailsService(UserRepository users, UserMapper mapper) { this.users = users; this.mapper = mapper; }
    @Override public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        var user = users.findByUsernameIgnoreCaseOrEmailIgnoreCase(login.trim(), login.trim())
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy username hoặc email."));
        return new CustomUserDetails(mapper.toDTO(user), user.getPassword());
    }
}
