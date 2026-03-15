package vn.clotheH.ClotheShop_prjwebjava.Service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Repository.UserRepository;

@Service
public class PasswordResetService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private JavaMailSender mailSender;

    public void sendResetLink(String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email không tồn tại"));

        String token = UUID.randomUUID().toString();

        user.setResetToken(token);
        user.setTokenExpiry(LocalDateTime.now().plusMinutes(15));
        userRepo.save(user);

        String link = "http://localhost:9000/reset-password?token=" + token;

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(email);
        msg.setSubject("Reset mật khẩu");
        msg.setText("Click link để đặt lại mật khẩu: " + link);

        mailSender.send(msg);
    }
}
