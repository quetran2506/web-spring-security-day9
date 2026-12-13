package vn.edu.hcmute.day9.example3.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import vn.edu.hcmute.day9.example3.dto.UserFormDTO;
import vn.edu.hcmute.day9.example3.repository.RoleRepository;
import vn.edu.hcmute.day9.example3.service.UserManagementService;

@Controller
@RequestMapping("/users")
public class UserController {
    private final UserManagementService users; private final RoleRepository roles;
    public UserController(UserManagementService users,RoleRepository roles){this.users=users;this.roles=roles;}
    @GetMapping public String list(@RequestParam(defaultValue="") String q,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size,Model model){
        model.addAttribute("result",users.search(q,page,size));model.addAttribute("q",q);return "users/list";
    }
    @GetMapping("/new") public String create(Model model){model.addAttribute("form",new UserFormDTO());model.addAttribute("roles",roles.findAll());return "users/form";}
    @GetMapping("/{id}/edit") public String edit(@PathVariable Long id,Model model){model.addAttribute("form",users.getForm(id));model.addAttribute("roles",roles.findAll());return "users/form";}
    @PostMapping("/save") public String save(@Valid @ModelAttribute("form") UserFormDTO form,BindingResult result,Model model){
        if(result.hasErrors()){model.addAttribute("roles",roles.findAll());return "users/form";}
        try{users.save(form);return "redirect:/users?saved";}catch(IllegalArgumentException ex){model.addAttribute("roles",roles.findAll());model.addAttribute("error",ex.getMessage());return "users/form";}
    }
    @PostMapping("/{id}/delete") public String delete(@PathVariable Long id){users.delete(id);return "redirect:/users?deleted";}
}
