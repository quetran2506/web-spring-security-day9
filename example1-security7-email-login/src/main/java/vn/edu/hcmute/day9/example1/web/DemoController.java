package vn.edu.hcmute.day9.example1.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DemoController {
    @GetMapping("/demo/hello") public String hello() { return "demo/hello"; }
    @GetMapping("/demo/user") public String user() { return "demo/user"; }
    @GetMapping("/demo/admin") public String admin() { return "demo/admin"; }
}
