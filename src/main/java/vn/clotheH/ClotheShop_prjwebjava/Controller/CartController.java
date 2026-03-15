package vn.clotheH.ClotheShop_prjwebjava.Controller;

import java.math.BigDecimal;
import java.security.Principal;
import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;
import vn.clotheH.ClotheShop_prjwebjava.Dto.CartItemNoLogin;
import vn.clotheH.ClotheShop_prjwebjava.Dto.cartNoLogin;
import vn.clotheH.ClotheShop_prjwebjava.Model.Cart;
import vn.clotheH.ClotheShop_prjwebjava.Model.OrderStatus;
import vn.clotheH.ClotheShop_prjwebjava.Model.OrderStatusHistory;
import vn.clotheH.ClotheShop_prjwebjava.Model.Product;
import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrder;
import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrderProduct;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Repository.OrderStatusHistoryRepository;
import vn.clotheH.ClotheShop_prjwebjava.Repository.SaleOrderProductRepository;
import vn.clotheH.ClotheShop_prjwebjava.Repository.UserRepository;
import vn.clotheH.ClotheShop_prjwebjava.Service.CartService;
import vn.clotheH.ClotheShop_prjwebjava.Service.EmailService;
import vn.clotheH.ClotheShop_prjwebjava.Service.OrderStatusHistoryService;
import vn.clotheH.ClotheShop_prjwebjava.Service.OrderStatusService;
import vn.clotheH.ClotheShop_prjwebjava.Service.ProductService;
import vn.clotheH.ClotheShop_prjwebjava.Service.SaleOrderService;
import vn.clotheH.ClotheShop_prjwebjava.Service.UserService;
import vn.clotheH.ClotheShop_prjwebjava.Service.VnPayService;



@Controller
public class CartController extends BaseController{

    @Autowired
    private CartService cartService;

    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private ProductService ps;
    
    @Autowired
    private OrderStatusService os;
    
    @Autowired
    private SaleOrderService saleOrderSer;
    
    @Autowired
    private UserService us;
    
    @Autowired
    private VnPayService vnpayService;
    
    @Autowired
    private SaleOrderProductRepository sopRepo;
    
    @Autowired
    private EmailService emailService;
    
    @Autowired
    private OrderStatusHistoryRepository orderStatusHistoryRepo;
    
    @PostMapping("/cart/add/{id}")
    public String addToCart(@RequestParam Integer productId,@PathVariable Integer id,
                            @RequestParam(defaultValue = "1") int qty,RedirectAttributes redirect,
                            Principal principal,Authentication authentication,
                            Model model
                            ){
    	User user = userRepo.findByUsername(principal.getName()).get();
        cartService.addToCart(user, productId, qty);
        redirect.addFlashAttribute("success", "Đã thêm vào giỏ hàng thành công!");
        return "redirect:/shop/products";
    }
    @PostMapping("/home/cart/add/{id}")
    public String HomeaddToCart(@RequestParam Integer productId,@PathVariable Integer id,
                            @RequestParam(defaultValue = "1") int qty,RedirectAttributes redirect,
                            Principal principal,Authentication authentication,
                            Model model
                            ){
    	User user = userRepo.findByUsername(principal.getName()).get();
        cartService.addToCart(user, productId, qty);
        redirect.addFlashAttribute("success", "Đã thêm vào giỏ hàng thành công!");
        return "redirect:/home";
    }
    @PostMapping("/related/cart/add/{id}")
    public String relatedaddToCart(@RequestParam Integer productId,@PathVariable Integer id,
                            @RequestParam(defaultValue = "1") int qty,RedirectAttributes redirect,
                            Principal principal,Authentication authentication,
                            Model model
                            ){
    	User user = userRepo.findByUsername(principal.getName()).get();
        cartService.addToCart(user, productId, qty);
        redirect.addFlashAttribute("success", "Đã thêm vào giỏ hàng thành công!");
        return "redirect:/shop/products/"+ id;
    }
    @GetMapping("/cart/{id}")
    public String viewCart(Model model,Principal principal,HttpSession session){
            Cart cart;
            User user = userRepo.findByUsername(principal.getName()).get();
            cart = cartService.getCart(user);
            model.addAttribute("user", user);
            model.addAttribute("cart", cart);

            return "customer/Cart/cart";
    }

    @PostMapping("/cart/update")
    public String update(@RequestParam Integer itemId,Model model,
                         @RequestParam int qty,Principal principal){
    	User user = userRepo.findByUsername(principal.getName()).get();
        cartService.updateQty(itemId, qty);
        return "redirect:/cart/"+ user.getId() ;
    }

    @GetMapping("/cart/delete/{id}")
    public String delete(@PathVariable Integer id,Principal principal){
    	User user = userRepo.findByUsername(principal.getName()).get();
        cartService.remove(id,user);
        return "redirect:/cart/"+ user.getId();
    }
    //CartNoLogin
    @PostMapping("/cart/add")
    @ResponseBody
    public Map<String, Object> addToCart(@RequestParam Integer productId,@RequestParam(defaultValue = "1") Integer addQuantity,@RequestParam String name,
    		HttpSession session){
    	cartNoLogin cart=getCarts(session);
    	Product p= ps.findById(productId);
    	int index= cart.findById(productId);
    	if(index == -1) {
    		CartItemNoLogin Item= new CartItemNoLogin(p.getId(),p.getName(),addQuantity,p.getSaleprice() != null && 
    				p.getSaleprice().compareTo(BigDecimal.ZERO) > 0 ? p.getSaleprice() : p.getPrice(),p.getAvatar());
    		
    		cart.getItems().add(Item);
    	}else {
    		int oldQantity= cart.getItems().get(index).getQuantity();
    		cart.getItems().get(index).setQuantity(oldQantity + addQuantity);
    	}
    	Map<String, Object> res= new HashMap<String, Object>();
    	res.put("success", true);
    	res.put("totalProducts", cart.getTotalProducts());
    	res.put("totalCartPrice", cart.getTotalCartPrice());
    	return res;
    }
    
    @GetMapping("/cart")
    public String cartView(Model model,HttpSession session) {
    	cartNoLogin cart= getCarts(session);
    	BigDecimal totalCartPrice = BigDecimal.ZERO;
    	String message= "Your cart is empty";
    	if(cart.getTotalProducts() >0) {
    		totalCartPrice=cart.getTotalCartPrice();
    		message= "Your cart has "+ cart.getTotalProducts() +" items";
    	}
    	model.addAttribute("totalCartPrice", totalCartPrice);
    	model.addAttribute("message", message);
    	model.addAttribute("cart", cart);
    	return "customer/Cart/cartNoLogin";
    }
    
    @PostMapping("/cart/update-quantity")
    @ResponseBody
    public Map<String, Object> updateQuantity(@RequestParam Integer productId, @RequestParam Integer quantity,HttpSession session){
    	Map<String, Object> res = new HashMap<String, Object>();
    	cartNoLogin cart= getCarts(session);
    	if(cart == null) {
    		res.put("success", false);
    		res.put("message", "cart is null");
    		return res;
    	}
    	int index= cart.findById(productId);
    	if(index == -1) {
    		res.put("success", false);
    		res.put("message", "product not found in cart");
    		return res;
    	}
    	cart.getItems().get(index).setQuantity(quantity);
    	res.put("success", true);
    	res.put("productId", productId);
    	res.put("totalProducts", cart.getTotalProducts());
    	res.put("totalCartPrice", cart.getTotalCartPrice());
    	res.put("totalPrice", cart.getItems().get(index).getTotalPrice());
    	return res;
    }
    @GetMapping("/product-cart-delete")
    public String DeleteProductCart(@RequestParam Integer id,HttpSession session) {
    	Product product= ps.findById(id);
    	cartNoLogin cart= getCarts(session);
    	if(cart.findById(id) != -1) {
    		cart.getItems().remove(cart.findById(id));
    	}
    	return "redirect:/cart";
    	
    }
    
    @PostMapping("/cart/checkout")
    @ResponseBody
    public Map<String,Object> checkout(@RequestParam String name,@RequestParam String email,@RequestParam String mobile,@RequestParam String address,
    		HttpSession session) throws Exception{
    	Map<String,Object> res= new HashMap<String, Object>();
    	if(name== null || name.trim().isEmpty()) {
    		res.put("success", false);
    		res.put("message", "Bạn chưa nhập tên");
    		return res;
    	}
    	if(mobile == null || mobile.trim().length() < 10) {
    		res.put("success", false);
    		res.put("message", "Bạn chưa nhập đúng số điện thoại");
    		return res;
    	}
    	if(address == null || address.trim().isEmpty()) {
    		res.put("success", false);
    		res.put("message", "Bạn chưa nhập địa chỉ");
    		return res;
    	}
    	if(email == null || email.trim().isEmpty()) {
    		res.put("success", false);
    		res.put("message", "Bạn chưa nhập email");
    		return res;
    	}
    	cartNoLogin cart= getCarts(session);
    	if(cart == null) {
    		res.put("success", false);
    		res.put("message", "Giỏ hàng rỗng ,không thể đặt");
    		return res;
    	}
    	if(cart.getItems() == null || cart.getItems().size() <= 0) {
    		res.put("success", false);
    		res.put("message", "Giỏ hàng rỗng ,không thể đặt");
    		return res;
    	}
    	SaleOrder saleOrder = new SaleOrder();
    	String code= mobile+ "_"+ new Date().getTime();
    	saleOrder.setId(null);
    	saleOrder.setCode(code);
    	saleOrder.setCreateDate(LocalDate.now());
    	saleOrder.setCustomerName(name);
    	saleOrder.setCustomerMobile(mobile);
    	saleOrder.setCustomerAddress(address);
    	saleOrder.setCustomerEmail(email);
    	saleOrder.setStatus(Boolean.TRUE);
    	saleOrder.setTotal(cart.getTotalCartPrice());
    	saleOrder.setPaymentMethod("COD");
    	OrderStatus orderStatus = os.findByName("Chờ xử lý");
    	if(orderStatus == null) {
    		res.put("success", false);
    		res.put("message", "Co Loi Khi tao don hang");
    		return res;
    	}
    	saleOrder.setOrderstatus(orderStatus);
    	
    	User user = loginUsered();
    	if(user.getUsername() == null || user.getUsername().trim().isEmpty()) {
    		user = us.findByUsername("customer");
    	}
    	saleOrder.setUserCreate(user);
    	for(CartItemNoLogin cartItem : cart.getItems()) {
    		SaleOrderProduct product= new SaleOrderProduct();
    		product.setId(null);
    		product.setName(cartItem.getName());
    		product.setPrice(cartItem.getPrice());
    		product.setQuantity(cartItem.getQuantity());
    		product.setCreateDate(LocalDate.now());
    		product.setStatus(Boolean.TRUE);
    		Product dbProduct=ps.findById(cartItem.getProductId());
    		if(dbProduct == null) {
    			res.put("success", false);
        		res.put("message", "Co Loi Khi tao don hang");
        		return res;
    		}
    		product.setProduct(dbProduct);
    		product.setSaleOrder(saleOrder);
    		saleOrder.addRelationalSaleOrderProduct(product);
    	}
    	saleOrderSer.insert(saleOrder);
    	
    	cart= new cartNoLogin();
    	session.setAttribute("CART", cart);
    	emailService.sendHtmlOrderMail(saleOrder);
    	res.put("success", true);
		res.put("message", "Ban Da Dat Hang Thanh Cong");
		return res;
    	
    }
    @GetMapping("/checkout/success")
    public String checkoutSuccess(Principal principal, Model model) {

        User user = us.findByUsername(principal.getName());
        Cart cart=cartService.getCart(user);
		model.addAttribute("user", user);
		model.addAttribute("cart", cart);
        SaleOrder order = saleOrderSer.getLatestOrderByUser(user);
        List<SaleOrderProduct> producOrder= sopRepo.findBySaleOrder(order);

        model.addAttribute("saleorder", order);
        model.addAttribute("productOrder", producOrder);
        return "customer/Order/PaymentSuccess";
    }
    @GetMapping("/order/detail/{id}")
    public String checkoutSuccess(Principal principal, Model model,@PathVariable Integer id) {

        User user = us.findByUsername(principal.getName());
        Cart cart=cartService.getCart(user);
		model.addAttribute("user", user);
		model.addAttribute("cart", cart);
        SaleOrder order = saleOrderSer.findById(id);
        List<SaleOrderProduct> producOrder= sopRepo.findBySaleOrder(order);
        List<OrderStatusHistory> orderStatusHistory= orderStatusHistoryRepo.findByOrder(order);
        String currentStatus = "Chờ xác nhận";
        if (!orderStatusHistory.isEmpty()) {
            currentStatus =
                orderStatusHistory.get(orderStatusHistory.size() - 1).getName();
        }
        model.addAttribute("saleorder", order);
        model.addAttribute("orderStatusHistory", orderStatusHistory);
        model.addAttribute("currentStatus", currentStatus);
        model.addAttribute("productOrder", producOrder);
        return "customer/Order/OrderDetail";
    }
    
    
}
