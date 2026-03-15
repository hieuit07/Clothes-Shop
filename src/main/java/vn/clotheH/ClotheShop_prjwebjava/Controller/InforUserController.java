package vn.clotheH.ClotheShop_prjwebjava.Controller;

import java.security.Principal;
import java.security.PublicKey;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import vn.clotheH.ClotheShop_prjwebjava.Dto.ChangePasswordDto;
import vn.clotheH.ClotheShop_prjwebjava.Model.Cart;
import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrder;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Service.CartService;
import vn.clotheH.ClotheShop_prjwebjava.Service.SaleOrderService;
import vn.clotheH.ClotheShop_prjwebjava.Service.UserService;

@Controller
public class InforUserController {
	@Autowired
	private UserService us;
	
	@Autowired
	private CartService cartser;
	
	@Autowired
	private SaleOrderService saleorderSer;
	
    @Autowired
    private PasswordEncoder passwordEncoder;
	
	@GetMapping("/user/profile")
	public String profile(Model model, Principal principal){
	    User user = us.findByUsername(principal.getName());
		Cart cart=cartser.getCart(user);
		model.addAttribute("user", user);
		model.addAttribute("cart", cart);
	    return "customer/User/inforuser";
	}
	
	@PostMapping("/user/update")
	public String updateProfile(@ModelAttribute User user,
            Principal principal,RedirectAttributes redirect
            ) {

		User User = us.findByUsername(principal.getName());
	    if(user.getFirstname() != null) {
	    	User.setFirstname(user.getFirstname());
	    }
	    if(user.getLastname() != null) {
	    	User.setLastname(user.getLastname());
	    }
	    if(user.getEmail() != null) {
	    	User.setEmail(user.getEmail());
	    }
	    if(user.getMobile() != null) {
	    	User.setMobile(user.getMobile());
	    }
	    if(user.getAddress() != null) {
	    	User.setAddress(user.getAddress());
	    }
        
		
		us.SaveUser(User);
		
		redirect.addFlashAttribute("success", "Cập nhật thông tin thành công!");
		return "redirect:/user/profile";
    }
	@GetMapping("/user/orders")
	public String orderHistory(Model model, Principal principal){
		User user = us.findByUsername(principal.getName());
		Cart cart=cartser.getCart(user);
		model.addAttribute("user", user);
		model.addAttribute("cart", cart);
	    List<SaleOrder> saleorders = saleorderSer.findByUserCreate(user);

	    model.addAttribute("saleorders", saleorders);
	    return "customer/Order/order";
	}
	@GetMapping("/user/change-password")
	public String DisplayChangePassword(Model model,Principal principal) {
		ChangePasswordDto changePassword= new ChangePasswordDto();
		User user = us.findByUsername(principal.getName());
		Cart cart=cartser.getCart(user);
		model.addAttribute("user", user);
		model.addAttribute("cart", cart);
		model.addAttribute("passwordDto", changePassword);
		return "customer/User/ChangePassword";
	}
	
	@PostMapping("/user/change-password/save")
	public String ChangePassword(@ModelAttribute("passwordDto") ChangePasswordDto passwordDto,BindingResult result,Principal principal,
			RedirectAttributes redirect,Model model) {
		User user = us.findByUsername(principal.getName());
		if(!passwordEncoder.matches(passwordDto.getOldPassword(), user.getPassword())) {
			result.rejectValue(
				    "oldPassword",
				    null,
				    "Mật khẩu cũ bị sai"
				);
		}
		if(passwordDto.getNewPassword().isEmpty()) {
			result.rejectValue("newPassword", null, "Chưa nhập mật khẩu mới");
		}
		if(passwordDto.getConfirmPassword().isEmpty()) {
			result.rejectValue("confirmPassword", null, "Chưa xác nhận mật khẩu mới");
		}
		if(!passwordDto.getConfirmPassword().equals(passwordDto.getNewPassword())) {
			model.addAttribute("error", "mật khẩu mới không khớp với xác nhận");
			Cart cart=cartser.getCart(user);
			model.addAttribute("user", user);
			model.addAttribute("cart", cart);
			model.addAttribute("passwordDto", passwordDto);
			
			return "customer/User/ChangePassword";
		}
		if(result.hasErrors()) {
			Cart cart=cartser.getCart(user);
			model.addAttribute("user", user);
			model.addAttribute("cart", cart);
			model.addAttribute("passwordDto", passwordDto);
			return "customer/User/ChangePassword";
		}
		user.setPassword(passwordEncoder.encode(passwordDto.getNewPassword()));
		us.SaveUser(user);
		redirect.addFlashAttribute("success", "Cập nhật mật khẩu thành công !");
		return "redirect:/home";
	}
}
