package vn.clotheH.ClotheShop_prjwebjava.Controller;

import java.math.BigDecimal;
import java.security.Principal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import vn.clotheH.ClotheShop_prjwebjava.Dto.CartItemNoLogin;
import vn.clotheH.ClotheShop_prjwebjava.Dto.FlashsaleDto;
import vn.clotheH.ClotheShop_prjwebjava.Dto.cartNoLogin;
import vn.clotheH.ClotheShop_prjwebjava.Model.Cart;
import vn.clotheH.ClotheShop_prjwebjava.Model.FlashSale;
import vn.clotheH.ClotheShop_prjwebjava.Model.Product;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Repository.UserRepository;
import vn.clotheH.ClotheShop_prjwebjava.Service.CartService;
import vn.clotheH.ClotheShop_prjwebjava.Service.FlashSaleService;
import vn.clotheH.ClotheShop_prjwebjava.Service.ProductService;

@Controller
public class FlashSaleController extends BaseController{
    @Autowired
    private FlashSaleService Flashsaleser;
    
    @Autowired
    private ProductService productService;
    
    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private CartService cartService;
    
    @GetMapping("/flash-sale")
    public String show(Model model,Principal principal){
    	if(principal != null && !"anonymousUser".equals(principal.getName())) {
    		User user = userRepo.findByUsername(principal.getName()).get();
    	    Cart cart = cartService.getCart(user);
            model.addAttribute("user", user);
            model.addAttribute("cart", cart);
    	}
    	User user = userRepo.findByUsername(principal.getName()).get();
	      model.addAttribute("User", user);
	      model.addAttribute("TimeNow", LocalDate.now());
        List<FlashSale> productFlashSale=Flashsaleser.getActiveSales();
        model.addAttribute("sales", productFlashSale);
        return "customer/product/flash-sale";
    }

    @PostMapping("/flash-sale/buy/{id}")
    public String buy(@PathVariable Integer id,
                       RedirectAttributes ra,Principal principal,HttpSession session){

        boolean ok = Flashsaleser.buy(id);
        FlashSale flash_sale= Flashsaleser.findById(id);
        if(ok){
        	if(principal != null && !"anonymousUser".equals(principal.getName())) {
        		User user = userRepo.findByUsername(principal.getName()).get();
        	    Cart cart = cartService.getCart(user);
                cartService.addToCartWithFlashSale(user, flash_sale.getProduct().getId(), flash_sale, 1);
                ra.addFlashAttribute("success",
                        "🎉 Mua thành công!");
        	}else {
        		cartNoLogin cart=getCarts(session);
        		Product p= productService.findById(flash_sale.getProduct().getId());
            	int index= cart.findById(flash_sale.getProduct().getId());
            	if(index == -1) {
            		CartItemNoLogin Item= new CartItemNoLogin(p.getId(),p.getName(),1,flash_sale.getSalePrice(),p.getAvatar());
            		
            		cart.getItems().add(Item);
            	}else {
            		int oldQantity= cart.getItems().get(index).getQuantity();
            		cart.getItems().get(index).setQuantity(oldQantity + 1);
            	}
            	ra.addFlashAttribute("success",
                        "🎉 Mua thành công!");
        		
        	}
            
        }else{
            ra.addFlashAttribute("error",
                "❌ Hết hàng hoặc có người mua trước!");
        }

        return "redirect:/home";
    }
    
 // Danh sách
    @GetMapping("/staff/flash-sale")
    public String list(Model model,Principal principal) {

        model.addAttribute("sales",Flashsaleser.getAll());
        User user = userRepo.findByUsername(principal.getName()).get();
	      model.addAttribute("User", user);
	      model.addAttribute("TimeNow", LocalDate.now());
        return "administrator/product/flashsale";
    }

    // Form tạo
    @GetMapping("/staff/flash-sale/create")
    public String create(Model model,Principal principal) {
    	User user = userRepo.findByUsername(principal.getName()).get();
	      model.addAttribute("User", user);
	      model.addAttribute("TimeNow", LocalDate.now());
        model.addAttribute("sale",new FlashsaleDto());

        model.addAttribute("products",productService.findAll());

        return "administrator/product/addFlashsale";
    }

    // Lưu
    @PostMapping("/staff/flash-sale/save")
    public String save(@ModelAttribute FlashsaleDto sale) {
    	FlashSale flash_sale= new FlashSale();
    	
    	flash_sale.setId(null);
    	flash_sale.setQuantity(sale.getQuantity());
    	flash_sale.setSalePrice(sale.getSalePrice());
    	flash_sale.setSold(0);
        flash_sale.setStartTime(sale.getStartTime());
        flash_sale.setEndTime(sale.getEndTime());
        flash_sale.setProduct(productService.findById(sale.getProduct_id()));
        flash_sale.setOriginalPrice(sale.getOriginalPrice());
        flash_sale.setVersion(0);
        Flashsaleser.save(flash_sale);

        return "redirect:/staff/flash-sale";
    }

    // Edit
    @GetMapping("/staff/flash-sale/edit/{id}")
    public String edit(@PathVariable Integer id,
                       Model model,Principal principal) {
    	User user = userRepo.findByUsername(principal.getName()).get();
	      model.addAttribute("User", user);
	      model.addAttribute("TimeNow", LocalDate.now());
        FlashSale flash_sale= Flashsaleser.findById(id);
        FlashsaleDto flash_Dto= new FlashsaleDto();
        flash_Dto.setId(flash_sale.getId());
        flash_Dto.setQuantity(flash_sale.getQuantity());
        flash_Dto.setOriginalPrice(flash_sale.getOriginalPrice());
        flash_Dto.setSalePrice(flash_sale.getSalePrice());
        flash_Dto.setProduct_id(flash_sale.getProduct().getId());
        flash_Dto.setSold(flash_sale.getSold());
        flash_Dto.setStartTime(flash_sale.getStartTime());
        flash_Dto.setEndTime(flash_sale.getEndTime());
        flash_Dto.setStatus(flash_sale.getStatus());
        model.addAttribute("sale",flash_Dto);

        return "administrator/product/editFlashsale";
    }
    
    @PostMapping("/staff/flash-sale/edit")
    public String edit_save(@ModelAttribute FlashsaleDto sale){
        FlashSale flash_sale= Flashsaleser.findById(sale.getId());
    	
    	flash_sale.setQuantity(sale.getQuantity());
    	flash_sale.setSalePrice(sale.getSalePrice());
        flash_sale.setStartTime(sale.getStartTime());
        flash_sale.setEndTime(sale.getEndTime());
        flash_sale.setProduct(productService.findById(sale.getProduct_id()));
        flash_sale.setOriginalPrice(sale.getOriginalPrice());
        Flashsaleser.save(flash_sale);
        return "redirect:/staff/flash-sale";
    }
    @PostMapping("/cart/updatesaleproduct")
    @ResponseBody
    public Map<String, Object> updateSaleProduct(@RequestParam Integer productIdValue,Principal principal,@RequestParam BigDecimal Oldprice,HttpSession session){
    	 Map<String, Object> res= new HashMap<String, Object>();
    	 System.out.println(productIdValue);
    	 System.out.println(Oldprice);
    	 User user;
    	 Product product_sale= productService.findById(productIdValue);
    	 if (principal != null && !"anonymousUser".equals(principal.getName())) {
        	user=userRepo.findByUsername(principal.getName()).get();
        	if(cartService.getCart(user).getCartproducts().contains(cartService.findByProductAndCart(product_sale, cartService.getCart(user)))) {
        		cartService.updateSaleProduct(productIdValue, user, Oldprice);
        	}
        	
    	 }else {
    		if(getCarts(session).findById(productIdValue) != -1) {
    		    cartService.updateSaleProductNologin(productIdValue, session, Oldprice);
    		}
    	 }
         
    	 res.put("success", "Update thành công");
    	 return res;
    }
    @GetMapping("/staff/flash-sale/delete/{id}")
    public String DeleteFlashsale(@PathVariable Integer id,Model model,Principal principal) {
    	if(id == null || id<1) {
    		model.addAttribute("sales",Flashsaleser.getAll());
            User user = userRepo.findByUsername(principal.getName()).get();
    	      model.addAttribute("User", user);
    	      model.addAttribute("TimeNow", LocalDate.now());
            return "administrator/product/flashsale";
		  }
		  Flashsaleser.DeleteFlashsale(id);
		  return "redirect:/staff/flash-sale";
    }

}
