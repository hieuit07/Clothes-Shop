package vn.clotheH.ClotheShop_prjwebjava.Controller;

import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import vn.clotheH.ClotheShop_prjwebjava.Model.Cart;
import vn.clotheH.ClotheShop_prjwebjava.Model.Comment;
import vn.clotheH.ClotheShop_prjwebjava.Model.Contacts;
import vn.clotheH.ClotheShop_prjwebjava.Model.FlashSale;
import vn.clotheH.ClotheShop_prjwebjava.Model.Product;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Repository.UserRepository;
import vn.clotheH.ClotheShop_prjwebjava.Service.CartService;
import vn.clotheH.ClotheShop_prjwebjava.Service.CommentService;
import vn.clotheH.ClotheShop_prjwebjava.Service.ContactService;
import vn.clotheH.ClotheShop_prjwebjava.Service.DashboardService;
import vn.clotheH.ClotheShop_prjwebjava.Service.FlashSaleService;
import vn.clotheH.ClotheShop_prjwebjava.Service.ProductService;
import vn.clotheH.ClotheShop_prjwebjava.Service.UserService;

@Controller
public class HomeController extends BaseController{
   @Autowired
   ProductService ps;
   
   @Autowired
   UserRepository userRepo;
   
   @Autowired
   private DashboardService dashboardService;
   
   @Autowired
   CartService cartser;
   
   @Autowired
   private ContactService contactSer;
   
   @Autowired
   private FlashSaleService Flashsaleser;
   @Autowired
   private CommentService cms;
   
   @Autowired
   private UserService us;
   
   @GetMapping("/home")
   public String homeView(Model model,Principal principal) {
	   List<Product> products=ps.findTop10Createnew();
	   Map<String, Object> data = dashboardService.getDashboardData();
	   if(principal != null && !"anonymousUser".equals(principal.getName())) {
		   User user = userRepo.findByUsername(principal.getName()).get();
		   Cart cart=cartser.getCart(user);
		   model.addAttribute("user", user);
		   model.addAttribute("cart", cart);
	   }
	   List<FlashSale> productFlashSale=Flashsaleser.getActiveSales();
       model.addAttribute("sales", productFlashSale);
       model.addAttribute("menu", "home");
	   model.addAttribute("products", products);
	   List<Product> TopSaleProduct= new ArrayList<Product>();
	   for(Object[] pro : (List<Object[]>)data.get("topSellingProducts")) {
		   Product product= ps.findByName((String)pro[0]);
		   TopSaleProduct.add(product);
	   }
	   model.addAttribute("bestSellers", TopSaleProduct);
	   return "customer/home.html";
   }
//   @GetMapping("/admin/home")
//   public String home() {
//	   return "administrator/HomePage.html";
//   }


   @GetMapping("/admin/home")
   public String dashboard(Model model,Principal principal) {
       
       Map<String, Object> data = dashboardService.getDashboardData();
       User user = userRepo.findByUsername(principal.getName()).get();
       model.addAttribute("totalRevenue", data.get("totalRevenue"));
       model.addAttribute("totalOrders", data.get("totalOrders"));
       model.addAttribute("totalUsers", data.get("totalUsers"));
       model.addAttribute("totalProducts", data.get("totalProducts"));
       model.addAttribute("User", user);
       model.addAttribute("TimeNow", LocalDate.now());
       model.addAttribute("revenueByMonth", data.get("revenueByMonth"));
       model.addAttribute("revenueByDay",data.get("revenueByDay"));
       model.addAttribute("ordersByMonth", data.get("ordersByMonth"));
       model.addAttribute("topSellingProducts", data.get("topSellingProducts"));
       return "administrator/HomePage.html";
   }
   @GetMapping("/contact")
   public String ViewContacts(Model model,Principal principal) {
	   if(principal != null && !"anonymousUser".equals(principal.getName())) {
		   User user = userRepo.findByUsername(principal.getName()).get();
		   Cart cart=cartser.getCart(user);
		   model.addAttribute("user", user);
		   model.addAttribute("cart", cart);
	   }
	   model.addAttribute("menu", "contacts");
	   return "customer/Contacts/Contacts";
   }
   @PostMapping("/contact/send")
   public String SendContacts(@RequestParam String name,
	        @RequestParam String email,
	        @RequestParam String subject,
	        @RequestParam String message,
	        RedirectAttributes redirect,
	        Model model) {
	   Contacts contacts= new Contacts();
	   contacts.setId(null);
	   contacts.setEmail(email);
	   contacts.setMessage(message);
	   contacts.setCreateDate(LocalDateTime.now());
	   contacts.setName(name);
	   contacts.setSubject(subject);
	   contactSer.saveContact(contacts);
	   redirect.addFlashAttribute("success", "Đã gửi thành công!");
	   return "redirect:/contact";
	   
   }
   @GetMapping("/staff/contact")
   public String ViewContactAdmin(Model model,Principal principal) {
	   List<Contacts> Contacts= contactSer.FindAll();
	   User user = userRepo.findByUsername(principal.getName()).get();
	   model.addAttribute("contacts", Contacts);
	   model.addAttribute("User", user);
       model.addAttribute("TimeNow", LocalDate.now());
       
	   return "customer/Contacts/ContactAdmin";
   }
   
   @GetMapping("/staff/contacts/view/{id}")
   public String ContactDetail(Model model,Principal principal,@PathVariable Integer id) {
	   Contacts contact=contactSer.findById(id);
	   User user = userRepo.findByUsername(principal.getName()).get();
	   model.addAttribute("User", user);
       model.addAttribute("TimeNow", LocalDate.now());
       model.addAttribute("contact", contact);
       return "customer/Contacts/ContactDetail";
	   
   }
   @GetMapping("/staff/comment")
	public String ViewComment(Model model,Principal principal) {
		User user = us.findByUsername(principal.getName());
		model.addAttribute("User", user);
	    model.addAttribute("TimeNow", LocalDate.now());
	    List<Comment> comments= cms.FindAll();
	    model.addAttribute("comments", comments);
	    return "administrator/Comment/CommentAdmin";
	}
   @GetMapping("/staff/comment/view/{id}")
   public String CommentDetail(Model model,Principal principal,@PathVariable Integer id) {
	   Comment comment= cms.findById(id);
	   User user = userRepo.findByUsername(principal.getName()).get();
	   model.addAttribute("User", user);
       model.addAttribute("TimeNow", LocalDate.now());
       model.addAttribute("comment", comment);
       return "administrator/Comment/CommentDetail";
	   
   }
}
