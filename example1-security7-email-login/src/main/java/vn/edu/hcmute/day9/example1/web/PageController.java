package vn.edu.hcmute.day9.example1.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    @GetMapping("/") public String home() { return "home"; }
    @GetMapping("/login") public String login() { return "auth/login"; }
    @GetMapping("/access-denied") public String denied() { return "access-denied"; }
}
