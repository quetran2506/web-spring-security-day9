package vn.edu.hcmute.day9.example2.web;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import vn.edu.hcmute.day9.example2.security.CustomUserDetails;

@ControllerAdvice
public class CurrentUserAdvice {
    @ModelAttribute("currentUser")
    public CustomUserDetails currentUser(Authentication auth) {
        return auth != null && auth.getPrincipal() instanceof CustomUserDetails user ? user : null;
    }
    @ModelAttribute("isAdmin")
    public boolean isAdmin(Authentication auth) {
        return auth != null && auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }
}
