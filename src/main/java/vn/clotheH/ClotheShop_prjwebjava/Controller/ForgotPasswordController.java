package vn.clotheH.ClotheShop_prjwebjava.Controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Repository.UserRepository;
import vn.clotheH.ClotheShop_prjwebjava.Service.PasswordResetService;

@Controller
public class ForgotPasswordController {

    @Autowired
    private PasswordResetService PasswordresetSer;

    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/forgot-password")
    public String forgotForm() {
        return "customer/ForgetPassword/forgot-password";
    }

    @PostMapping("/forgot-password")
    public String processForgot(@RequestParam String email, Model model) {
        try {
            PasswordresetSer.sendResetLink(email);
            model.addAttribute("msg", "Đã gửi link về email!");
        } catch (Exception e) {
            model.addAttribute("error", "Email không tồn tại hoặc chưa đúng !");
        }
        return "customer/ForgetPassword/forgot-password";
    }

    @GetMapping("/reset-password")
    public String resetForm(@RequestParam String token, Model model) {
        User user = userRepo.findByResetToken(token)
                .orElseThrow(() -> new RuntimeException("Token không hợp lệ"));

        if (user.getTokenExpiry().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Token hết hạn");
        }

        model.addAttribute("token", token);
        return "customer/ForgetPassword/reset-password";
    }

    @PostMapping("/reset-password")
    public String processReset(@RequestParam String token,
                               @RequestParam String password) {

        User user = userRepo.findByResetToken(token)
                .orElseThrow(() -> new RuntimeException("Token không hợp lệ"));

        user.setPassword(passwordEncoder.encode(password));
        user.setResetToken(null);
        user.setTokenExpiry(null);
        userRepo.save(user);

        return "redirect:/login?resetSuccess";
    }
}

