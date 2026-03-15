package vn.clotheH.ClotheShop_prjwebjava.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import vn.clotheH.ClotheShop_prjwebjava.Model.OrderStatus;
import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrder;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Repository.OrderStatusRepository;
import vn.clotheH.ClotheShop_prjwebjava.Repository.ProductRepository;
import vn.clotheH.ClotheShop_prjwebjava.Repository.SaleOrderRepository;
import vn.clotheH.ClotheShop_prjwebjava.Repository.UserRepository;

@Service
public class SaleOrderService {
	  private final SaleOrderRepository sRepo;
	  private final OrderStatusRepository ostRepo;
	  private UserRepository userRepository;
	  private ProductRepository productRepository;
	  
	  public SaleOrderService(SaleOrderRepository sRepo,OrderStatusRepository ostRepo,ProductRepository productRepository,UserRepository userRepository) {
		super();
		this.sRepo = sRepo;
		this.ostRepo=ostRepo;
		this.productRepository=productRepository;
		this.userRepository= userRepository;
	}
	  public List<SaleOrder> findAll(){
		  return sRepo.findAll();
	  }
	  public SaleOrder findById(Integer id) {
		  return sRepo.findById(id).orElse(null);
	  }
	  public SaleOrder findByCode(String code) {
		  return sRepo.findByCode(code).get();
	  }
	  public SaleOrder insert(SaleOrder saleOrder) {
		  return sRepo.save(saleOrder);
	  }
	  public List<SaleOrder> findByUserCreate(User user){
		  return sRepo.findByUserCreate(user);
	  }
	  public SaleOrder getLatestOrderByUser(User user) {
		    return sRepo
		            .findTopByUserCreateOrderByIdDesc(user).orElse(null);
		            
		}
	  public void markPaid(String orderCode){
		    SaleOrder saleOrder = sRepo.findByCode(orderCode).get();
		    OrderStatus orderPAID= ostRepo.findByName("Đã thanh toán");
		    saleOrder.setOrderstatus(orderPAID);
		    sRepo.save(saleOrder);
		}
	  public void markPayfail(String orderCode){
		    SaleOrder saleOrder = sRepo.findByCode(orderCode).get();
		    OrderStatus orderPAID= ostRepo.findByName("Chờ xử lý");
		    saleOrder.setOrderstatus(orderPAID);
		    sRepo.save(saleOrder);
		}
	  public Page<SaleOrder> findAll(int page,int size,String column,String direction){
		  Sort sort= direction.equalsIgnoreCase("desc") ? Sort.by(column).descending() : Sort.by(column).ascending();
		  Pageable pageable= PageRequest.of(page, size, sort);
		  return sRepo.findAll(pageable);
	  }
	  public Page<SaleOrder> search(String keyword,Integer orderStatusId,Boolean status,LocalDateTime fromDate,
			  LocalDateTime toDate,Pageable pageable){
		  Specification<SaleOrder> spec= (root, query, cb) -> cb.conjunction();
		  if(keyword != null && !keyword.trim().isEmpty()) {
			  String kw="%" +keyword.trim().toLowerCase() + "%";
			  spec=spec.and((root,q,cb) -> {
				  List<Predicate> ors = new ArrayList<>(); // Danh sach ket hop dieu kien tim kiem
			        ors.add(cb.like(cb.lower(root.get("customerName")), kw));
			        ors.add(cb.like(cb.lower(root.get("description")), kw));
			        ors.add(cb.like(cb.lower(root.get("customerMobile")), kw));
			        ors.add(cb.like(cb.lower(root.get("customerEmail")), kw));
			        ors.add(cb.like(cb.lower(root.get("customerAddress")), kw));
			        Join<SaleOrder, OrderStatus> os = root.join("orderstatus", JoinType.LEFT);
			        ors.add(cb.like(cb.lower(os.get("name")), kw));
			        return cb.or(ors.toArray(new Predicate[0]));
			  });
		  }
		  if(orderStatusId != null && orderStatusId != 0) {
			  spec= spec.and((root,q,cb) -> {
				  Join<SaleOrder, OrderStatus> os=root.join("orderstatus", JoinType.INNER);
				  return cb.equal(os.get("id"), orderStatusId);
			  });
		  }
		// Status
		  if (status != null) {
		      spec = spec.and((root, q, cb) -> cb.equal(root.get("status"), status));
		  }

		  if (fromDate != null) { // Lọc từ date
		      // Nếu có giờ thì dùng LocalDate và LocalDateTime
		      spec = spec.and((root, q, cb) -> cb.greaterThanOrEqualTo(
		              root.get("createDate"), fromDate));
		  }

		  if (toDate != null) { // đến date
		      spec = spec.and((root, q, cb) -> cb.lessThanOrEqualTo(
		              root.get("createDate"), toDate));
		  }

		  return sRepo.findAll(spec, pageable);
	  }
//	  public Map<String, Object> getDashboardData() {
//	        Map<String, Object> data = new HashMap <>();
//
//	        data.put("totalRevenue", sRepo.getTotalRevenue());
//	        data.put("totalOrders", sRepo.countOrders());
//	        data.put("totalUsers", userRepository.countUsers());
//	        data.put("totalProducts", productRepository.countProducts());
//
//	        data.put("revenueByMonth", sRepo.revenueByMonth());
//	        data.put("ordersByMonth", sRepo.ordersByMonth());
//
//	        return data;
//	    }
}
