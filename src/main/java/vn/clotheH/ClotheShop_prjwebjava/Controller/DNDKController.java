package vn.clotheH.ClotheShop_prjwebjava.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import vn.clotheH.ClotheShop_prjwebjava.Model.Role;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Repository.UserRepository;
import vn.clotheH.ClotheShop_prjwebjava.Service.RoleService;
import vn.clotheH.ClotheShop_prjwebjava.Service.UserService;

@Controller
public class DNDKController {
	@Autowired
	private UserService us;
	
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private RoleService roleSer;
    
    @GetMapping("/home/register")
    public String viewRegister() {
    	return "customer/DNDK/register";
    }
	@PostMapping("/register")
	public String register(@RequestParam String username,
	                       @RequestParam String password,
	                       @RequestParam String email,
	                       @RequestParam String confirmPassword
	                       ) {

	    if (us.findByUsername(username) != null) {
	        return "redirect:/home/register?exis";
	    }
        Role roleUser= roleSer.findById(3);
	    User u = new User();
	    
	    u.setId(null);
	    u.setEmail(email);
	    u.setUsername(username);
	    u.setPassword(passwordEncoder.encode(password));
	    u.addRelationalUserRole(roleUser);
	    System.out.println(passwordEncoder.encode(password));
	    us.SaveUser(u);
	    return "redirect:/login?success";
	}
	@GetMapping("/login")
    public String viewLogin() {
    	return "customer/DNDK/login";
    }
}
