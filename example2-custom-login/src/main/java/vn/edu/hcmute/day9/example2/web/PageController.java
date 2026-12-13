package vn.edu.hcmute.day9.example2.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    @GetMapping("/") public String home() { return "home"; }
    @GetMapping("/login") public String login() { return "auth/login"; }
    @GetMapping("/profile") public String profile() { return "profile"; }
    @GetMapping("/admin") public String admin() { return "admin"; }
    @GetMapping("/access-denied") public String denied() { return "access-denied"; }
}
