package vn.clotheH.ClotheShop_prjwebjava.Controller;

import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;
import vn.clotheH.ClotheShop_prjwebjava.Dto.CategoryDto;
import vn.clotheH.ClotheShop_prjwebjava.Model.Category;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Service.CategoryService;
import vn.clotheH.ClotheShop_prjwebjava.Service.UserService;


@Controller
@RequestMapping("/staff/category")
public class CategoryController {
	 
	@Autowired
	private CategoryService cs;
	
	@Autowired 
	private UserService us;
	
     @GetMapping({"/",""})
//     public String viewAll(final Model model) {
//    	 //yêu cầu dữ lieuj từ DB(Gọi service)
//    	 List<Category> categories = cs.findAll();
//    	 model.addAttribute("categories",categories);
//    	 return "administrator/category/category";
//     }
     
//     public String viewAllsortbyname(final Model model) {
//    	 //yêu cầu dữ lieu từ DB(Gọi service)
//    	 List<Category> categories = cs.findAllAndSortByName();
//    	 model.addAttribute("categories",categories);
//    	 return "administrator/category/category";
//     }
//     public String viewAllandSort(@RequestParam(required = false) String column,@RequestParam(defaultValue = "asc") String direction ,Model model) {
//    	 List<Category> categories= cs.findAllAndSort(column,direction);
//    	 model.addAttribute("categories", categories);
//    	 model.addAttribute("column", column);
//    	 model.addAttribute("direction",direction);
//    	 return "administrator/category/category";
//     }
//     public String viewAllSortAndPagination(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "3") int size,
//    		 @RequestParam(required = false,defaultValue ="name" ) String column,
//    		 @RequestParam(defaultValue = "asc") String direction,Model model) {
//    	    if(column == null || column.isBlank()) {
//    	    	column= "name";
//    	    }
//    	    Sort.Direction dir= direction.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
//    	    PageRequest pageable = PageRequest.of(page, size,Sort.by(dir,column));
//    	    Page<Category> CategoriesPage= cs.findAllSortAndPageable(pageable);
//    	    model.addAttribute("CategoriesPage", CategoriesPage);
//    	    model.addAttribute("categories", CategoriesPage.getContent());
//    	    model.addAttribute("column", column);
//            model.addAttribute("direction",direction);
//            model.addAttribute("currentPage", page);
//            model.addAttribute("PageSize", size);
//            return "administrator/category/category";
//     }
     public String home(Model model,@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "3") int size,
    		 @RequestParam(required = false,defaultValue ="name" ) String column,Principal principal,
    		 @RequestParam(defaultValue = "asc") String direction,@RequestParam(required = false) String name,
    		 @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fromDate,
    		 @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate toDate) {
    	 User user = us.findByUsername(principal.getName());
    	 model.addAttribute("User", user);
         model.addAttribute("TimeNow", LocalDate.now());
    	 Sort.Direction dir= direction.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
         PageRequest pageable = PageRequest.of(page, size,Sort.by(dir,column));
         LocalDateTime fromInclusive = null;
         LocalDateTime toInclusive= null;
         if(toDate != null) {
        	 toInclusive = toDate.atTime(LocalTime.MAX);
         }
         if(fromDate != null) {
        	 fromInclusive = fromDate.atStartOfDay();
         }
         Page<Category> pageData =cs.findAllSortPageableAndSearch(name,fromInclusive,toInclusive,pageable);
         model.addAttribute("categoriesPage", pageData);
         model.addAttribute("categories", pageData.getContent());
         model.addAttribute("currentPage", page);
         model.addAttribute("PageSize", size);
         model.addAttribute("column", column);
         model.addAttribute("direction",direction);
         model.addAttribute("name", name);
         model.addAttribute("fromDate", fromDate);
         model.addAttribute("toDate", toDate);
         return "administrator/category/category";
     }
     @GetMapping({"/add"})
     public String addCategory(Model model,Principal principal) {
    	 CategoryDto categoryDto =new CategoryDto();
    	 List<Category> categories= cs.findAll();
    	 List<User> users= us.FindAll();
    	 categoryDto.setCreateDate(LocalDate.now());
    	 User user = us.findByUsername(principal.getName());
    	 model.addAttribute("User", user);
         model.addAttribute("TimeNow", LocalDate.now());
    	 model.addAttribute("categoryDto",categoryDto);
    	 model.addAttribute("categories",categories);
    	 model.addAttribute("users",users);
    	 model.addAttribute("saveError",false);
    	 return "administrator/category/add";
     }
     
     @PostMapping("/add/save")
     public String saveNewCategory(final Model model,@Valid @ModelAttribute CategoryDto categoryDto,BindingResult result,Principal principal) {
    	 if(cs.existsByName(categoryDto.getName())) {
    		 result.rejectValue("name", null,"the name is already used");
    	 }
    	 if(categoryDto.getCreateDate() == null) {
    		 result.rejectValue("createDate", null,"the create date is not chosen");
    	 }
    	 if(categoryDto.getCreateById() ==null || categoryDto.getCreateById() ==0) {
    		 result.rejectValue("createById", null,"the user create category is not chosen");
    	 }
    	 if(result.hasErrors()) {
    		 List<User> users=us.FindAll();
    		 List<Category> categories= cs.findAll();
    		 model.addAttribute("categoryDto",categoryDto);
    		 model.addAttribute("categories",categories);
    		 model.addAttribute("users", users);
    		 User user = us.findByUsername(principal.getName());
	   	      model.addAttribute("User", user);
	   	      model.addAttribute("TimeNow", LocalDate.now());
    		 return "administrator/category/add";
    	 }
    	
    	 categoryDto.setUpdateDate(null);
    	 try {
    		 cs.insert(categoryDto);
    	 }catch(Exception e){
    		 e.printStackTrace();
    		 List<User> users=us.FindAll();
    		 List<Category> categories= cs.findAll();
    		 model.addAttribute("categoryDto",categoryDto);
    		 model.addAttribute("categories",categories);
    		 model.addAttribute("users", users);
    		 model.addAttribute("saveErrror", true);
    		 
    		 return "administrator/category/add";
    	 }
    	 return "redirect:/staff/category";
     }
     
     @GetMapping("/edit")
     public String editCategory(final Model model,@RequestParam int id,Principal principal) {
    	 Category category =cs.findById(id);
    	 if(category == null) {
    		 return "redirect:/staff/category";
    	 }
    	 CategoryDto categoryDto = new CategoryDto();
    	 categoryDto.setName(category.getName());
    	 if(category.getParentCategory() != null) {
    		 categoryDto.setCategoryId(category.getParentCategory().getId());
    	 }
    	 
    	 if(category.getCreateBy() != null) {
    		 categoryDto.setCreateById(category.getCreateBy().getId());
    	 }
    	 
    	 if(category.getUpdateBy() != null) {
    		 categoryDto.setUpdateById(category.getUpdateBy().getId());
    	 }
    	 User user = us.findByUsername(principal.getName());
    	 model.addAttribute("User", user);
         model.addAttribute("TimeNow", LocalDate.now());
    	 categoryDto.setCreateDate(category.getCreateDate());
    	 categoryDto.setUpdateDate(LocalDate.now());
    	 categoryDto.setDescription(category.getDescription());
    	 categoryDto.setStatus(category.getStatus());
    	 model.addAttribute("categoryDto",categoryDto);
    	 model.addAttribute("category", category);
    	 List<User> users=us.FindAll();
    	 List<Category> categories=cs.findAll();
    	 model.addAttribute("categories",categories);
    	 model.addAttribute("users", users);
    	 return "administrator/category/edit";
     }
     @PostMapping("/edit/save")
     public String saveEditCategory(final Model model,@Valid @ModelAttribute CategoryDto categoryDto,BindingResult result,@RequestParam Integer id,Principal principal) {
    	 Category category= cs.findById(id);
    	 if(category == null) {
    		 return "redirect:/staff/category";
    	 }
    	 if(categoryDto.getCategoryId() != null && categoryDto.getCategoryId() != 0) {
    		 Category parent =cs.findById(categoryDto.getCategoryId());
    		 if(parent != null && categoryDto.getName().equalsIgnoreCase(parent.getName())) {
    			 result.rejectValue("categoryId", null,"the parent's name must be diferent from child's name");
    		 }
    	 }
    	 if(!categoryDto.getName().equalsIgnoreCase(category.getName()) && cs.existsByName(categoryDto.getName())) {
    		 result.rejectValue("name", null,"the name is already used");
    	 }
    	 if(categoryDto.getCreateDate()==null) {
    		 result.rejectValue("createDate", null,"the create date is not chosen");
    	 }
    	 if(categoryDto.getUpdateDate()==null) {
    		 result.rejectValue("updateDate", null,"the update date is not chosen");
    	 }
    	 
    	 if(categoryDto.getUpdateById()==null || categoryDto.getUpdateById() == 0) {
    		 result.rejectValue("updateById", null,"the user update is not chosen");
    	 }
    	 if(result.hasErrors()) {
    		 List<User> users= us.FindAll();
    		 List<Category> categories= cs.findAll();
    		 model.addAttribute("category", category);
    		 model.addAttribute("categoryDto",categoryDto);
    		 model.addAttribute("categories",categories);
    		 model.addAttribute("users", users);
    		 User user = us.findByUsername(principal.getName());
	   	      model.addAttribute("User", user);
	   	      model.addAttribute("TimeNow", LocalDate.now());
    		 return "administrator/category/edit";
    	 }
    	 
    	 try {
    		 cs.update(id,categoryDto);
    	 }catch(Exception e) {
    		 e.printStackTrace();
    		 List<User> users= us.FindAll();
    		 List<Category> categories= cs.findAll();
    		 model.addAttribute("categoryDto",categoryDto);
    		 model.addAttribute("categories",categories);
    		 model.addAttribute("users", users);
    		 model.addAttribute("saveErrror", true);
    		 return "administrator/category/edit";
    	 }
    	 return "redirect:/staff/category";
    }
    @GetMapping("/delete")
    public String deleteCategory(@RequestParam Integer id) {
    	if(id != null && id > 0) {
    		cs.inactive(id);
    	}
    	return "redirect:/staff/category";
    }
}

