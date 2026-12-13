package vn.edu.hcmute.day9.example3.web;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import vn.edu.hcmute.day9.example3.domain.User;
import vn.edu.hcmute.day9.example3.dto.ProductDTO;
import vn.edu.hcmute.day9.example3.security.CustomUserDetails;
import vn.edu.hcmute.day9.example3.service.ProductManagementService;

@Controller
@RequestMapping("/products")
public class ProductController {
    private final ProductManagementService products;
    public ProductController(ProductManagementService products){this.products=products;}
    @GetMapping public String list(@RequestParam(defaultValue="") String q,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="8") int size,Authentication auth,Model model){
        boolean signedIn=auth!=null&&auth.getPrincipal() instanceof CustomUserDetails;
        Page<ProductDTO> result=signedIn?products.search(q,page,size,current(auth),isAdmin(auth)):products.searchPublic(q,page,size);
        model.addAttribute("result",result);model.addAttribute("q",q);return "products/list";
    }
    @GetMapping("/new") public String create(Model model){model.addAttribute("form",new ProductDTO());return "products/form";}
    @GetMapping("/{id}/edit") public String edit(@PathVariable Long id,Authentication auth,Model model){model.addAttribute("form",products.get(id,current(auth),isAdmin(auth)));return "products/form";}
    @PostMapping("/save") public String save(@Valid @ModelAttribute("form") ProductDTO form,BindingResult result,
                                              @RequestParam(required=false) MultipartFile image,Authentication auth,Model model){
        if(result.hasErrors())return "products/form";
        try{products.save(form,image,current(auth),isAdmin(auth));return "redirect:/products?saved";}
        catch(RuntimeException ex){model.addAttribute("error",ex.getMessage());return "products/form";}
    }
    @PostMapping("/{id}/delete") public String delete(@PathVariable Long id,Authentication auth){products.delete(id,current(auth),isAdmin(auth));return "redirect:/products?deleted";}
    private User current(Authentication auth){return ((CustomUserDetails)auth.getPrincipal()).getUser();}
    private boolean isAdmin(Authentication auth){return auth.getAuthorities().stream().anyMatch(a->a.getAuthority().equals("ROLE_ADMIN"));}
}
