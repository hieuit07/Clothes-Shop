package vn.clotheH.ClotheShop_prjwebjava.Controller;

import org.springframework.web.bind.annotation.ModelAttribute;

import jakarta.servlet.http.HttpSession;
import vn.clotheH.ClotheShop_prjwebjava.Dto.cartNoLogin;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;


public class BaseController {
	public cartNoLogin getCarts(HttpSession session) {
    	cartNoLogin cart= (cartNoLogin) session.getAttribute("CART");
    	if(cart == null) {
    		cart= new cartNoLogin();
    		session.setAttribute("CART", cart);
    	}
    	return cart;
    }
    @ModelAttribute("totalProducts")
    public Integer totalProducts(HttpSession session) {
    	cartNoLogin cart = getCarts(session);
    	if(cart== null) {
    		return 0;
    	}
    	return cart.getTotalProducts();
    }
    @ModelAttribute("loginUsered")
    public User loginUsered() {
    	return new User();
    }
}
