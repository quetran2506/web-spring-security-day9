package vn.edu.hcmute.day9.example3.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import vn.edu.hcmute.day9.example3.domain.User;
import vn.edu.hcmute.day9.example3.service.ProductManagementService;
import vn.edu.hcmute.day9.example3.service.UserManagementService;

@Controller
public class PageController {
    private final UserManagementService users; private final ProductManagementService products;
    public PageController(UserManagementService users,ProductManagementService products){this.users=users;this.products=products;}
    @GetMapping("/") public String home(Model model){model.addAttribute("featuredProducts",products.newest(10));return "home";}
    @GetMapping("/dashboard") public String dashboard(Model model, User currentUser){
        model.addAttribute("userCount",users.countUsers());model.addAttribute("productCount",products.countAll());
        model.addAttribute("myProductCount",products.countFor(currentUser));return "dashboard";
    }
    @GetMapping("/login") public String login(){return "auth/login";}
    @GetMapping("/access-denied") public String denied(){return "access-denied";}
}
