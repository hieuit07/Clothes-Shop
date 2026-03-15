package vn.clotheH.ClotheShop_prjwebjava.Controller;

import java.math.BigDecimal;
import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;
import vn.clotheH.ClotheShop_prjwebjava.Model.Cart;
import vn.clotheH.ClotheShop_prjwebjava.Model.CartProduct;
import vn.clotheH.ClotheShop_prjwebjava.Model.OrderStatus;
import vn.clotheH.ClotheShop_prjwebjava.Model.OrderStatusHistory;
import vn.clotheH.ClotheShop_prjwebjava.Model.Product;
import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrder;
import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrderProduct;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Repository.UserRepository;
import vn.clotheH.ClotheShop_prjwebjava.Service.CartService;
import vn.clotheH.ClotheShop_prjwebjava.Service.EmailService;
import vn.clotheH.ClotheShop_prjwebjava.Service.OrderStatusHistoryService;
import vn.clotheH.ClotheShop_prjwebjava.Service.OrderStatusService;
import vn.clotheH.ClotheShop_prjwebjava.Service.ProductService;
import vn.clotheH.ClotheShop_prjwebjava.Service.SaleOrderService;
import vn.clotheH.ClotheShop_prjwebjava.Service.VnPayService;


@Controller
public class OrderController {
   @Autowired
   private UserRepository userRepo;
   
   @Autowired
   private CartService cartService;
   
   @Autowired
   private OrderStatusService os;
   
   @Autowired
   private SaleOrderService saleOrderSer;
   
   @Autowired
   private ProductService ps;
   
   @Autowired
   private EmailService emailService;
   
   @Autowired
   private VnPayService vnpayService;
   
   @Autowired
   private OrderStatusHistoryService orderStatusHistorySer;
   
//   @GetMapping("/cart/checkout")
//   public String InsertInfoUser() {
//	   return "customer/Order/checkout";
//   }
   @PostMapping("/cart/checkout/success")
   @ResponseBody
   public Map<String, Object> Checkout(Principal principal,@RequestParam BigDecimal totalPrice){
	    User user = userRepo.findByUsername(principal.getName()).get();
        Cart cart = cartService.getCart(user);
        Map<String,Object> res= new HashMap<String, Object>();
	   	
	   	if(cart == null || cart.getCartproducts().size() == 0) {
	   		res.put("success", false);
	   		res.put("message", "Giỏ hàng rỗng ,không thể đặt");
	   		return res;
	   	}
	   	
	   	SaleOrder saleOrder = new SaleOrder();
	   	String code= user.getId() + "_"+ new Date().getTime();
	   	saleOrder.setId(null);
	   	saleOrder.setCode(code);
	   	saleOrder.setCreateDate(LocalDate.now());
	   	saleOrder.setCustomerName(user.getUsername());
	   	saleOrder.setCustomerMobile(user.getMobile());
	   	saleOrder.setCustomerAddress(user.getAddress());
	   	saleOrder.setCustomerEmail(user.getEmail());
	   	saleOrder.setStatus(Boolean.TRUE);
	   	saleOrder.setTotal(totalPrice);
	   	
	   	OrderStatus orderStatus = os.findByName("Chờ xử lý");
	   	if(orderStatus == null) {
	   		res.put("success", false);
	   		res.put("message", "Co Loi Khi tao don hang");
	   		return res;
	   	}
	   	saleOrder.setOrderstatus(orderStatus);
	   	saleOrder.setUserCreate(user);
	   	for(CartProduct cartItem : cart.getCartproducts()) {
	   		SaleOrderProduct product= new SaleOrderProduct();
	   		product.setId(null);
	   		product.setName(cartItem.getProduct().getName());
	   		product.setPrice(cartItem.getProduct().getPrice());
	   		product.setQuantity(cartItem.getQuantity());
	   		product.setCreateDate(LocalDate.now());
	   		product.setStatus(Boolean.TRUE);
	   		Product dbProduct=cartItem.getProduct();
	   		if(dbProduct == null) {
	   			res.put("success", false);
	       		res.put("message", "Co Loi Khi tao don hang");
	       		return res;
	   		}
	   		product.setProduct(dbProduct);
	   		saleOrder.addRelationalSaleOrderProduct(product);
	   	}
	   	saleOrderSer.insert(saleOrder);
	   	
	   	cartService.clearCart(user);
	   	
	   	res.put("success", true);
		res.put("message", "Ban Da Dat Hang Thanh Cong");
		return res;
	   }
   //vnpay 
   @PostMapping("/checkout")
   public String payWithVnpay(@RequestParam BigDecimal totalPrice,@RequestParam String paymentMethod,Principal principal,RedirectAttributes redirect,
		   @RequestParam String username,@RequestParam String mobile,@RequestParam String address) 
		   throws Exception {
	   User user = userRepo.findByUsername(principal.getName()).get();
       Cart cart = cartService.getCart(user);
       SaleOrder saleOrder = new SaleOrder();
	   	String code= user.getId() + "_"+ new Date().getTime();
	   	saleOrder.setId(null);
	   	saleOrder.setCode(code);
	   	saleOrder.setCreateDate(LocalDate.now());
	   	saleOrder.setCustomerName(username);
	   	saleOrder.setCustomerMobile(mobile);
	   	saleOrder.setCustomerAddress(address);
	   	saleOrder.setCustomerEmail(user.getEmail());
	   	saleOrder.setStatus(Boolean.TRUE);
	   	saleOrder.setPaymentMethod(paymentMethod);
	   	saleOrder.setTotal(totalPrice);
	   	
	   	OrderStatus orderStatus = os.findByName("Chờ xử lý");
	   	saleOrder.setOrderstatus(orderStatus);
	   	saleOrder.setUserCreate(user);
	   	
	   	for(CartProduct cartItem : cart.getCartproducts()) {
	   		SaleOrderProduct product= new SaleOrderProduct();
	   		product.setId(null);
	   		product.setName(cartItem.getProduct().getName());
	   		product.setPrice(cartItem.getProduct().getPrice());
	   		product.setQuantity(cartItem.getQuantity());
	   		product.setCreateDate(LocalDate.now());
	   		product.setStatus(Boolean.TRUE);
	   		Product dbProduct=cartItem.getProduct();
	   		product.setProduct(dbProduct);
	   		saleOrder.addRelationalSaleOrderProduct(product);
	   	}
	   	OrderStatusHistory orderStatusHistory= new OrderStatusHistory();
	   	orderStatusHistory.setId(null);
	   	orderStatusHistory.setName("Chờ xác nhận");
	   	orderStatusHistory.setNote("Đang xác nhận đơn hàng");
	   	orderStatusHistory.setCreateDate(LocalDateTime.now());
	   	saleOrder.addRelationalOrderStatusHistory(orderStatusHistory);
	   	
	   	SaleOrder saleOrderInsert=saleOrderSer.insert(saleOrder);
	   	
	   	
	   	if ("VNPAY".equals(paymentMethod)) {
	   	    String orderId = saleOrderInsert.getCode();
	   	    String url = vnpayService.createPaymentUrl(totalPrice, orderId);
	   	    System.out.println(url);
	   	    return "redirect:" + url;
	   	}
	   	if("COD".equals(paymentMethod)) {
	   		cartService.clearCart(user);
	   		emailService.sendHtmlOrderMail(saleOrderInsert);
	   		redirect.addFlashAttribute("success", "Đã đặt hàng thành công!");	   
	   	}

        return "redirect:/cart/" + user.getId() ;
   }
   
   @GetMapping("/vnpay/return")
   public String vnpayReturn(HttpServletRequest request,Principal principal) throws Exception {
	   User user = userRepo.findByUsername(principal.getName()).get();
       // 1. Lấy dữ liệu trả về
       String orderCode = request.getParameter("vnp_TxnRef");
       String responseCode = request.getParameter("vnp_ResponseCode");
       String amount = request.getParameter("vnp_Amount");
       String secureHash = request.getParameter("vnp_SecureHash");

       // 2. Verify chữ ký VNPay (BẮT BUỘC)
//       if(!vnpayService.verify(request)){
//           return "redirect:/checkout/fail";
//       }

       // 3. Lấy Order trong DB
       SaleOrder saleorder = saleOrderSer.findByCode(orderCode);

       if(saleorder == null) return "redirect:/checkout/fail";

       // 4. Check số tiền (chống sửa link)
       long payAmount = Long.parseLong(amount) / 100;

       if(saleorder.getTotal().longValue() != payAmount){
           return "redirect:/checkout/fail";
       }

       // 5. Xử lý kết quả
       if ("00".equals(responseCode)) {
    	   saleOrderSer.markPaid(orderCode); // 👈 TỰ UPDATE DB 
   	   	   cartService.clearCart(user);
   	   	   emailService.sendHtmlOrderMail(saleorder);
    	   return "redirect:/checkout/success";
       } else {
           saleOrderSer.markPayfail(orderCode);
       }

       return "00".equals(responseCode)
               ? "redirect:/checkout/success"
               : "redirect:/checkout/fail";
   }
//   @GetMapping("/checkout/success")
//   public String viewCheckout() {
//	   return "customer/Order/DisplayPaymentTF";
//   }
   @GetMapping("/staff/order")
   public String Home(Model model,HttpServletRequest request,@RequestParam(defaultValue = "0") int page,Principal principal,
		   @RequestParam(defaultValue = "5") int size,@RequestParam(defaultValue = "createDate") String column,
		   @RequestParam(defaultValue = "desc") String direction,@RequestParam(required = false) String keyword,@RequestParam(required = false) Integer orderStatusId,
		   @RequestParam(required = false) String status,@RequestParam(required = false) LocalDate fromDate,@RequestParam(required = false) LocalDate toDate) {
	      Boolean statusBool =null;
	      User user = userRepo.findByUsername(principal.getName()).get();
	      model.addAttribute("User", user);
	      model.addAttribute("TimeNow", LocalDate.now());
		  if("true".equalsIgnoreCase(status)) {
			  statusBool=Boolean.TRUE;
		  }
		  if("false".equalsIgnoreCase(status)) {
			  statusBool=Boolean.FALSE;
		  }
		  if(fromDate != null && toDate != null && fromDate.compareTo(toDate) > 0) {
			  LocalDate d = fromDate;
			  fromDate= toDate;
			  toDate=d;
		  }
		  LocalDateTime fromInclusive = null;
	      LocalDateTime toInclusive= null;
		  if(toDate != null) {
			  toInclusive= toDate.atTime(LocalTime.MAX);
		  }
		  if(fromDate != null) {
			  fromInclusive= fromDate.atStartOfDay();
		  }
		  List<SaleOrder> orders = saleOrderSer.findAll();

	        Map<Integer, String> statusMap = new HashMap<>();

	        for (SaleOrder o : orders) {

	            String currentStatus = orderStatusHistorySer.getCurrentStatus(o.getId());

	            statusMap.put(o.getId(), currentStatus);
	        }
		  Sort.Direction dir= direction.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
		  PageRequest pageable= PageRequest.of(page, size,Sort.by(dir,column));
		  Page<SaleOrder> ordersPage = saleOrderSer.search(
			        keyword,
			        orderStatusId == null ? 0 : orderStatusId,
			        statusBool,
			        fromInclusive,
			        toInclusive,
			        pageable);

			model.addAttribute("orders", ordersPage.getContent());
			model.addAttribute("ordersPage", ordersPage);

			model.addAttribute("currentPage", page);
			model.addAttribute("pageSize", size);
			model.addAttribute("column", column);
			model.addAttribute("direction", direction);
			model.addAttribute("orderStatusId", orderStatusId);
			model.addAttribute("keyword", keyword);
			model.addAttribute("fromDate", fromDate);
			model.addAttribute("toDate", toDate);
			model.addAttribute("status", status);

			model.addAttribute("orderStatuses", os.findAll());

			model.addAttribute("nextDir", "asc".equalsIgnoreCase(direction) ? "desc" : "asc");
			model.addAttribute("requestURI", request.getRequestURI()); // Lay URL hien tai
			model.addAttribute("statusMap", statusMap);
			return "administrator/Orders/order";
   }
   @PostMapping("/staff/order/update-delivery-status")
   @ResponseBody
   public Map<String, Object> updateDeliveryStatus(@RequestParam Integer orderId,@RequestParam String status ) {

       Map<String, Object> res = new HashMap<>();

       try {

           SaleOrder order =
               saleOrderSer.findById(orderId);

           if (order == null) {
               res.put("success", false);
               return res;
           }

           orderStatusHistorySer.saveNewStatus(
               order,
               status
           );

           res.put("success", true);

       } catch (Exception e) {

           e.printStackTrace();
           res.put("success", false);
       }

       return res;
   }
   @PostMapping("/user/order/cancel")
   @ResponseBody
   public Map<String, Object> cancelOrder(
           @RequestParam Integer orderId,
           Principal principal) {

       Map<String, Object> res = new HashMap<>();

       try {

           SaleOrder order =
               saleOrderSer.findById(orderId);

           if (order == null) {
               res.put("success", false);
               res.put("message", "Không tìm thấy đơn!");
               return res;
           }

           // Check chủ đơn (bảo mật)
           if (!order.getUserCreate().getUsername()
                   .equals(principal.getName())) {

               res.put("success", false);
               res.put("message", "Không có quyền!");
               return res;
           }

           // Lấy status hiện tại
           String current =
               orderStatusHistorySer.getCurrentStatus(order.getId());

           // Chỉ cho hủy khi còn PENDING
           if (!"Chờ xác nhận".equals(current)) {

               res.put("success", false);
               res.put("message", "Đơn đã xử lý, không thể hủy!");
               return res;
           }

           // Lưu history
           orderStatusHistorySer.saveNewStatus(order, "Đã bị hủy");

           res.put("success", true);
           res.put("message", "Hủy đơn hàng thành công");

       } catch (Exception e) {

           e.printStackTrace();
           res.put("success", false);
           res.put("message", "Lỗi hệ thống!");
       }

       return res;
   }
}
