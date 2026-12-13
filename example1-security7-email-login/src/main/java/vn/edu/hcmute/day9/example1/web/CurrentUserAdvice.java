package vn.edu.hcmute.day9.example1.web;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import vn.edu.hcmute.day9.example1.security.CustomUserDetails;

@ControllerAdvice
public class CurrentUserAdvice {
    @ModelAttribute("currentUser")
    public CustomUserDetails currentUser(Authentication authentication) {
        return authentication != null && authentication.getPrincipal() instanceof CustomUserDetails user ? user : null;
    }

    @ModelAttribute("isAdmin")
    public boolean isAdmin(Authentication authentication) {
        return authentication != null && authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }
}
