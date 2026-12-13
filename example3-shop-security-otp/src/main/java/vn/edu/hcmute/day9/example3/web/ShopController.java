package vn.edu.hcmute.day9.example3.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import vn.edu.hcmute.day9.example3.service.ProductManagementService;

@Controller
@RequestMapping("/shop/products")
public class ShopController {
    private final ProductManagementService products;
    public ShopController(ProductManagementService products) { this.products = products; }
    @GetMapping("/{id}") public String details(@PathVariable Long id, Model model) {
        model.addAttribute("product", products.publicDetails(id));
        return "products/detail";
    }
}
