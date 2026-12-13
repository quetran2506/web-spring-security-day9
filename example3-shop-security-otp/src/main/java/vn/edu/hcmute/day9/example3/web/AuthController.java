package vn.edu.hcmute.day9.example3.web;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import vn.edu.hcmute.day9.example3.dto.RegisterDTO;
import vn.edu.hcmute.day9.example3.service.AccountService;

@Controller
public class AuthController {
    private final AccountService accounts;
    public AuthController(AccountService accounts){this.accounts=accounts;}
    @GetMapping("/register") public String register(Model model){model.addAttribute("form",new RegisterDTO());return "auth/register";}
    @PostMapping("/register") public String register(@Valid @ModelAttribute("form") RegisterDTO form,BindingResult result,Model model){
        if(result.hasErrors())return "auth/register";
        if(!form.getPassword().equals(form.getConfirmPassword())){
            model.addAttribute("error","Mật khẩu xác nhận không khớp.");
            return "auth/register";
        }
        try {String email=accounts.register(form);model.addAttribute("email",email);return "auth/verify";}
        catch(IllegalArgumentException ex){model.addAttribute("error",ex.getMessage());return "auth/register";}
    }
    @GetMapping("/verify") public String verify(@RequestParam(required=false) String email,Model model){model.addAttribute("email",email==null?"":email);return "auth/verify";}
    @PostMapping("/verify") public String verify(@RequestParam String email,@RequestParam String code,Model model){
        if(accounts.verifyRegistration(email,code)){model.addAttribute("message","Xác nhận thành công. Bạn có thể đăng nhập.");return "auth/login";}
        model.addAttribute("email",email);model.addAttribute("error","OTP không đúng, đã hết hạn hoặc vượt số lần thử.");return "auth/verify";
    }
    @PostMapping("/resend-otp") public String resend(@RequestParam String email,Model model){
        try{accounts.resendRegistrationOtp(email);model.addAttribute("message","Đã tạo mã OTP mới; xem terminal ở chế độ local.");}
        catch(IllegalArgumentException ex){model.addAttribute("error",ex.getMessage());}
        model.addAttribute("email",email);return "auth/verify";
    }
    @GetMapping("/forgot-password") public String forgot(){return "auth/forgot";}
    @PostMapping("/forgot-password") public String sendReset(@RequestParam String email,Model model){
        try{accounts.sendResetOtp(email);model.addAttribute("email",email);model.addAttribute("sent",true);model.addAttribute("message","Mã OTP đã được gửi; nếu chạy local hãy xem terminal.");}
        catch(IllegalArgumentException ex){model.addAttribute("error",ex.getMessage());}
        return "auth/forgot";
    }
    @PostMapping("/forgot-password/verify") public String verifyReset(@RequestParam String email,@RequestParam String code,HttpSession session,Model model){
        if(accounts.verifyResetOtp(email,code)){session.setAttribute("verifiedResetEmail",email);model.addAttribute("verified",true);model.addAttribute("email",email);return "auth/reset";}
        model.addAttribute("email",email);model.addAttribute("sent",true);model.addAttribute("error","OTP không đúng, hết hạn hoặc vượt số lần thử.");return "auth/forgot";
    }
    @PostMapping("/reset-password") public String reset(@RequestParam String password,@RequestParam String confirmPassword,HttpSession session,Model model){
        Object value=session.getAttribute("verifiedResetEmail");
        if(value==null){model.addAttribute("error","Phiên xác nhận đã hết hạn. Hãy yêu cầu OTP mới.");return "auth/forgot";}
        if(password==null||password.length()<8||!password.equals(confirmPassword)){model.addAttribute("email",value);model.addAttribute("error","Mật khẩu phải có ít nhất 8 ký tự và hai ô phải trùng nhau.");return "auth/reset";}
        accounts.resetPassword(value.toString(),password);session.removeAttribute("verifiedResetEmail");model.addAttribute("message","Đổi mật khẩu thành công. Hãy đăng nhập lại.");return "auth/login";
    }
}
