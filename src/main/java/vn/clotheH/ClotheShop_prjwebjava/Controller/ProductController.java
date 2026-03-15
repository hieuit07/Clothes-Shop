package vn.clotheH.ClotheShop_prjwebjava.Controller;

import java.math.BigDecimal;
import java.security.Principal;
import java.security.PublicKey;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import vn.clotheH.ClotheShop_prjwebjava.Dto.CartItemNoLogin;
import vn.clotheH.ClotheShop_prjwebjava.Dto.cartNoLogin;
import vn.clotheH.ClotheShop_prjwebjava.Model.Cart;
import vn.clotheH.ClotheShop_prjwebjava.Model.Category;
import vn.clotheH.ClotheShop_prjwebjava.Model.Comment;
import vn.clotheH.ClotheShop_prjwebjava.Model.Product;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Service.CartService;
import vn.clotheH.ClotheShop_prjwebjava.Service.CategoryService;
import vn.clotheH.ClotheShop_prjwebjava.Service.CommentService;
import vn.clotheH.ClotheShop_prjwebjava.Service.ProductService;
import vn.clotheH.ClotheShop_prjwebjava.Service.UserService;

@Controller
@RequestMapping("/shop/products")
public class ProductController extends BaseController{
    @Autowired
    ProductService ps;
    
    @Autowired
    CategoryService cs;
    
    @Autowired
    private CommentService cms;
    
    @Autowired
    private UserService us;
    
    @Autowired
    private CartService cartser;
    
    
	@GetMapping({"/",""})
	public String displayshop(Model model,@RequestParam(required = false) String brand,@RequestParam(required = false) Integer categoryId,
			@RequestParam(required = false) BigDecimal priceFrom,@RequestParam(required = false) BigDecimal priceTo,@RequestParam(required = false) String size,
			@RequestParam(defaultValue = "ASC") String sort,@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "6") int Size,
			@RequestParam(defaultValue = "price") String column,Principal principal) {
		   if(principal != null) {
			   User user = us.findByUsername(principal.getName());
			   Cart cart=cartser.getCart(user);
			   model.addAttribute("user", user);
			   model.addAttribute("cart", cart);
		   }
		if(priceFrom != null && priceTo != null && priceFrom.compareTo(priceTo) > 0) {
			  BigDecimal p = priceFrom;
			  priceFrom = priceTo;
			  priceTo=p;
		  }
		Sort.Direction dir= sort.equalsIgnoreCase("ASC") ? Sort.Direction.ASC : Sort.Direction.DESC;
		PageRequest pageable= PageRequest.of(page, Size,Sort.by(dir,column));
		Page<Product> productPage= ps.filterAndSort(brand, categoryId, priceFrom, priceTo, size, pageable);
		List<Category> categories= cs.findAllActive();
		List<String> brands=ps.selectDistandBrand();
		List<String> Sizes=ps.selectDistandSize();
		model.addAttribute("categories", categories);
		model.addAttribute("products", productPage.getContent());
		model.addAttribute("productPage", productPage);
		model.addAttribute("brands", brands);
		model.addAttribute("Sizes", Sizes);
		model.addAttribute("menu", "shop");
		return "customer/product/shop";
	}
	@GetMapping("/search")
	public String displayresultfind(@RequestParam String keyword,Model model,@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "6") int Size,Principal principal) {
		if(principal != null) {
			   User user = us.findByUsername(principal.getName());
			   Cart cart=cartser.getCart(user);
			   model.addAttribute("user", user);
			   model.addAttribute("cart", cart);
		   }
		PageRequest pageable= PageRequest.of(page, Size);
		Page<Product> ProductFind= ps.findProducts(keyword,pageable);
		List<Category> categories= cs.findAllActive();
		List<String> brands=ps.selectDistandBrand();
		List<String> Sizes=ps.selectDistandSize();
		model.addAttribute("categories", categories);
		model.addAttribute("brands", brands);
		model.addAttribute("Sizes", Sizes);
		model.addAttribute("products", ProductFind.getContent());
		model.addAttribute("productPage", ProductFind);
		model.addAttribute("menu", "shop");
		return "customer/product/shop";
	}
	
	@GetMapping("/{product_id}")
	public String displaydetailProduct(Model model,@PathVariable Integer product_id ,@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "6") int Size,Principal principal) {
		if(principal != null) {
			   User user = us.findByUsername(principal.getName());
			   Cart cart=cartser.getCart(user);
			   model.addAttribute("user", user);
			   model.addAttribute("cart", cart);
		   }
		Product product= ps.findById(product_id);
		if(product != null) {
			List<Product> productsNotId= ps.SelectProductWithTheSameCategory(product.getCategory().getId(),product_id);
			List<Comment> comments = cms.getAllCommentByProductId(product.getId());

			model.addAttribute("product", product);
			model.addAttribute("productRelated", productsNotId);
			model.addAttribute("comments", comments);
			model.addAttribute("newComment", new Comment());
			model.addAttribute("menu", "shop");
			return "customer/product/product-detail";
		}
		
		return "redirect:/shop/products";
	}
	
	@PostMapping("/{id}/comment")
	public String addComment(@PathVariable Integer id,@ModelAttribute("newComment") Comment comment,BindingResult result,Principal principal) {
        if(comment.getContent() == null) {
        	result.rejectValue("content", null, "Bình luận không được để trống");
        }
        
	    Product product = ps.findById(id);
	    if(principal != null) {
	       User user = us.findByUsername(principal.getName());
	       comment.setUser(principal != null ? user : us.findByUsername("customer"));
	    }else {
	    	comment.setUser(us.findByUsername("customer"));
	    }
        comment.setId(null);
	    comment.setProduct(product);
	    comment.setCreatedAt(LocalDateTime.now());
	    cms.save(comment);

	    return "redirect:/shop/products/" + id;
	}
	
	@PostMapping("/productdetail/add")
	public String addToCart(@RequestParam("productId") Integer productId,
	                        @RequestParam("quantity") Integer quantity,
	                        HttpSession session,RedirectAttributes redirect,Principal principal){
        cartNoLogin cart=getCarts(session);
        Product p= ps.findById(productId);
        System.out.println("Sale = " + p.getSaleprice());
        System.out.println("Price = " + p.getPrice());
    	int index= cart.findById(productId);
    	if(principal != null && !"anonymousUser".equals(principal.getName())) {
    		User user = us.findByUsername(principal.getName());
            cartser.addToCart(user, productId, quantity);
    	}else {
    		if(index == -1) {
        		CartItemNoLogin Item= new CartItemNoLogin(p.getId(),p.getName(),quantity,p.getSaleprice() != null 
        				&& p.getSaleprice().compareTo(BigDecimal.ZERO) > 0 ? p.getSaleprice() : p.getPrice(),p.getAvatar());
        		
        		cart.getItems().add(Item);
        	}else {
        		int oldQantity= cart.getItems().get(index).getQuantity();
        		cart.getItems().get(index).setQuantity(oldQantity + quantity);
        	}
    	}
    	
    	redirect.addFlashAttribute("success", "Đã thêm vào giỏ hàng thành công!");
	    

	    return "redirect:/shop/products/" + productId;
	}
	
}
