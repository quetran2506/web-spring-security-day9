package vn.edu.hcmute.day9.example3.web;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import vn.edu.hcmute.day9.example3.domain.User;
import vn.edu.hcmute.day9.example3.security.CustomUserDetails;

@ControllerAdvice
public class CurrentUserAdvice {
    @ModelAttribute("currentUser") public User currentUser(Authentication auth) {
        if (auth == null || !(auth.getPrincipal() instanceof CustomUserDetails details)) return null;
        return details.getUser();
    }
    @ModelAttribute("isAdmin") public boolean isAdmin(Authentication auth) {
        return auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }
}
