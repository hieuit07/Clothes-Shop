package vn.clotheH.ClotheShop_prjwebjava.Controller;

import java.math.BigDecimal;
import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import vn.clotheH.ClotheShop_prjwebjava.Dto.ProductDto;
import vn.clotheH.ClotheShop_prjwebjava.Model.Category;
import vn.clotheH.ClotheShop_prjwebjava.Model.Product;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Service.CategoryService;
import vn.clotheH.ClotheShop_prjwebjava.Service.ProductService;
import vn.clotheH.ClotheShop_prjwebjava.Service.UserService;


@Controller
@RequestMapping("/staff/product")
public class ProductAdminController {
	@Autowired
	  private ProductService ps;
	  
	  @Autowired
	  private UserService us;
	  
	  @Autowired
	  private CategoryService cs;
	  
	  @GetMapping({"/",""})
	  public String home(Model model,HttpServletRequest request,@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5") int size,Principal principal,
			  @RequestParam(defaultValue = "name") String column,@RequestParam(defaultValue = "asc") String direction,@RequestParam(required = false) String keyword,
			  @RequestParam(required = false) Integer categoryId,@RequestParam(required = false) String status,@RequestParam(required = false) BigDecimal fromPrice,
			  @RequestParam(required = false) BigDecimal toPrice,@RequestParam(required = false) LocalDate fromDate,@RequestParam(required = false) LocalDate toDate) {
		  Boolean statusBool =null;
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
		  if(fromPrice != null && toPrice != null && fromPrice.compareTo(toPrice) >0 ) {
			  BigDecimal d = fromPrice;
			  fromPrice= toPrice;
			  toPrice=d;
		  }
		  LocalDateTime fromInclusive = null;
	      LocalDateTime toInclusive= null;
		  if(toDate != null) {
			  toInclusive= toDate.atTime(LocalTime.MAX);
		  }
		  if(fromDate != null) {
			  fromInclusive= fromDate.atStartOfDay();
		  }
		  Sort.Direction dir= direction.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
		  
		  PageRequest pageable= PageRequest.of(page, size,Sort.by(dir,column));
		  Page<Product> productsPage= ps.search(
				   keyword,categoryId == null ? 0: categoryId,
						   statusBool,
						   fromPrice,
						   toPrice,
						   fromInclusive,
						   toInclusive,
						   pageable
				  
				  );
		  User user = us.findByUsername(principal.getName());
	    	 model.addAttribute("User", user);
	         model.addAttribute("TimeNow", LocalDate.now());
		  model.addAttribute("products", productsPage.getContent());
		  model.addAttribute("productsPage", productsPage);
		  
		  model.addAttribute("currentPage", page);
		  model.addAttribute("pageSize", size);
		  model.addAttribute("column", column);
		  model.addAttribute("direction", direction);
		  
		  model.addAttribute("categoryId", categoryId);
		  model.addAttribute("keyword", keyword);
		  model.addAttribute("fromDate", fromDate);
		  model.addAttribute("toDate", toDate);
		  model.addAttribute("status", status);
		  
		  model.addAttribute("fromPrice", fromPrice);
		  model.addAttribute("toPrice", toPrice);
		  model.addAttribute("categories", cs.findAllActive());
		  return "administrator/product/display.html";
		  
	  }
	  
	  @GetMapping("/add")
	  public String add(final Model model,Principal principal) {
		  ProductDto productDto= new ProductDto();
		  List<User> users= us.FindAll();
		  List<Category> categories= cs.findAllActive();
		  User user = us.findByUsername(principal.getName());
	      model.addAttribute("User", user);
	      model.addAttribute("TimeNow", LocalDate.now());
		  model.addAttribute("users", users);
		  model.addAttribute("categories", categories);
		  model.addAttribute("productDto", productDto);
		  return "administrator/product/addproduct.html";
	  }
	  @PostMapping("/add/save")
	  public String saveAddProduct(Model model,@Valid @ModelAttribute ProductDto productDto,BindingResult result ,@RequestParam("avatarFile") MultipartFile avartarFile,
			  @RequestParam MultipartFile[] imageFiles,Principal principal
			  ) {
		  if(productDto.getCategoryId() == null || productDto.getCategoryId() ==0) {
			  result.rejectValue("categoryId", null, "chưa chọn danh mục sản phẩm");
		  }
		  if(ps.existsByName(productDto.getName())) {
			  result.rejectValue("name", null, "Tên sản phẩm đã đc sử dụng");
		  }
		  if(productDto.getCreateDate() == null) {
			  result.rejectValue("createDate", null,"chưa chọn ngày tạo sp");
		  }
		  if(productDto.getCreateById() == null || productDto.getCreateById() == 0) {
			  result.rejectValue("createById", null, "chưa chọn người tạo sản phẩm");
		  }
		  if(result.hasErrors()) {
			  List<User> users=us.FindAll();
			  List<Category> categories= cs.findAllActive();
			  model.addAttribute("users", users);
			  model.addAttribute("categories", categories);
			  model.addAttribute("productDto", productDto);
			  User user = us.findByUsername(principal.getName());
		      model.addAttribute("User", user);
		      model.addAttribute("TimeNow", LocalDate.now());
			  return "administrator/product/addproduct.html";
		  }
		  productDto.setUpdateDate(null);
		  productDto.setUpdateById(null);
		  try {
			  ps.insert(productDto,avartarFile,imageFiles);
		  }catch(Exception e) {
			  e.printStackTrace();
			  List<User> users=us.FindAll();
			  List<Category> categories= cs.findAllActive();
			  model.addAttribute("users", users);
			  model.addAttribute("categories", categories);
			  model.addAttribute("productDto", productDto);
			  return "administrator/product/addproduct.html";
		  }
		  return "redirect:/staff/product";
	  }
	  @GetMapping("/edit")
	  public String edit(Model model,@RequestParam Integer id,Principal principal) {
		  if(id == null || id<1) {
			  List<Product> products= ps.findAll();
			  model.addAttribute("products",products);
			  return "administrator/product/display";
		  }
		  Product product=ps.findById(id);
		  if(product == null) {
			  List<Product> products= ps.findAll();
			  model.addAttribute("products",products);
			  return "administrator/product/display";
		  }
		  ProductDto productDto= new ProductDto();
		 
		  if(product.getCreateBy() != null) {
			  productDto.setCreateById(product.getCreateBy().getId());
		  }else {
			  productDto.setCreateById(null);
		  }
		  if(product.getUpdateBy() != null) {
			  productDto.setUpdateById(product.getUpdateBy().getId());
		  }else {
			  productDto.setUpdateById(null);
		  }
		  
		  if(product.getCategory() != null) {
			  productDto.setCategoryId(product.getCategory().getId());
		  }else {
			  productDto.setCategoryId(null);
		  }
		  
		  productDto.setDetailDescription(product.getDetailDescription());
		  productDto.setIsHot(product.getIsHot());
		  productDto.setName(product.getName());
		  productDto.setPrice(product.getPrice());
		  productDto.setSaleprice(product.getSaleprice());
		  productDto.setSeo(product.getSeo());
		  productDto.setShortDescription(product.getShortDescription());
		  productDto.setStatus(product.getStatus());
		  productDto.setUpdateDate(product.getUpdateDate());
		  productDto.setCreateDate(product.getCreateDate());
		  User user = us.findByUsername(principal.getName());
	      model.addAttribute("User", user);
	      model.addAttribute("TimeNow", LocalDate.now());
		  model.addAttribute("productDto", productDto);
		  model.addAttribute("product", product);
		  List<User> users= us.FindAll();
		  List<Category> categories= cs.findAllActive();
		  model.addAttribute("categories", categories);
		  model.addAttribute("users",users);
		  
		  return "administrator/product/editProduct";
	  }
	  
	  @PostMapping("/edit/save")
	  public String saveEditProduct(Model model,@Valid @ModelAttribute ProductDto productDto,BindingResult result ,@RequestParam("avatarFile") MultipartFile avartarFile,
			  @RequestParam MultipartFile[] imageFiles,@RequestParam Integer id,Principal principal) {
		  if(id == null || id<1) {
			  List<Product> products= ps.findAll();
			  model.addAttribute("products",products);
			  return "administrator/product/display";
		  }
		  Product product = new Product();
		  product.setId(id);
		  if(ps.existsByNameExceptId(productDto.getName(),id)) {
			  result.rejectValue("name", null, "Tên sản phẩm đã đc sử dụng");
		  }
		  if(productDto.getCategoryId() == null || productDto.getCategoryId() == 0) {
			  result.rejectValue("categoryId", null,"Chưa chọn danh mục sản phẩm");
			  
		  }
		  if(productDto.getCreateDate() == null) {
			  result.rejectValue("createDate", null,"chưa chọn ngày tạo sp");
		  }
		  if(productDto.getCreateById() == null || productDto.getCreateById() == 0) {
			  result.rejectValue("createById", null, "chưa chọn người tạo sản phẩm");
		  }
		  
		  if(result.hasErrors()) {
			  List<User> users=us.FindAll();
			  List<Category> categories= cs.findAllActive();
			  model.addAttribute("users", users);
			  model.addAttribute("categories", categories);
			  model.addAttribute("productDto", productDto);
			  model.addAttribute("product",product);
			  User user = us.findByUsername(principal.getName());
		      model.addAttribute("User", user);
		      model.addAttribute("TimeNow", LocalDate.now());
			  return "administrator/product/editProduct";
		  }
		  try {
			  ps.update(productDto,id,avartarFile,imageFiles);
		  }catch (Exception e) {
			  e.printStackTrace();
			  List<User> users=us.FindAll();
			  List<Category> categories= cs.findAllActive();
			  model.addAttribute("users", users);
			  model.addAttribute("categories", categories);
			  model.addAttribute("productDto", productDto);
			  model.addAttribute("product",product);
			  return "administrator/product/editProduct";
		}
		  return "redirect:/staff/product";
		  
	  }
	  @GetMapping("/delete")
	  public String deleteProduct(@RequestParam Integer id,Model model) {
		  if(id == null || id<1) {
			  List<Product> products= ps.findAll();
			  model.addAttribute("products",products);
			  return "administrator/product/display";
		  }
		  ps.DeleteProduct(id);
		  return "redirect:/staff/product";
		  
	  }
}
