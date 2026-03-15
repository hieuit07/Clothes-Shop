package vn.clotheH.ClotheShop_prjwebjava.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import vn.clotheH.ClotheShop_prjwebjava.Dto.CategoryDto;
import vn.clotheH.ClotheShop_prjwebjava.Model.Category;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Repository.CategoryRepository;
import vn.clotheH.ClotheShop_prjwebjava.Repository.UserRepository;




@Service
public class CategoryService {
	 private final CategoryRepository crp;
	 private final UserRepository urp;

	   public CategoryService(CategoryRepository crp,UserRepository urp) {
		this.crp = crp;
		this.urp=urp;
	   }
	   public List<Category> findAllActive(){
		   return crp.findByStatusTrue();
	   }
	   public List<Category> findAll() {
			return crp.findAll();
		   }
	   public Boolean existsByName(String name) {
			  return crp.existsByName(name);
		   }
		   public Category findById(Integer id) {
			  return crp.findById(id).get();
		}
		   public List<Category> findAllAndSort(String column,String direction){
			   if(column == null || column.isBlank()) {
				   return findAll();
			   }
			   Sort sort=("desc".equalsIgnoreCase(direction)) ? Sort.by(column).descending() : Sort.by(column).ascending();
			   return crp.findAll(sort);
		   }
		   public Page<Category> findAllSortAndPageable(Pageable pageable){
			   return crp.findAll(pageable);
		   }
		   public Page<Category> findAllSortPageableAndSearch(String name,LocalDateTime fromDate,LocalDateTime toDate,Pageable pageable){
			   Specification<Category> spec =Specification.where(null);
			   if(name != null && !name.isBlank()) {
				   spec= spec.and((root,q,cb)->cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
			   }
			   if(fromDate != null) {
				   spec= spec.and((root,q,cb) -> cb.greaterThanOrEqualTo(root.get("createDate"), fromDate));
			   }
			   if(toDate != null) {
				   spec= spec.and((root,q,cb) -> cb.lessThanOrEqualTo(root.get("createDate"), toDate));
			   }
			   return crp.findAll(spec,pageable);
		   }
		   public Category insert(CategoryDto categoryDto) {
				
				Category category = new Category();
				category.setId(null);

				category.setName(categoryDto.getName());
				category.setDescription(categoryDto.getDescription());
				category.setStatus(categoryDto.getStatus() != null ? categoryDto.getStatus() : Boolean.TRUE);

				// Ngày: nếu muốn tự set tại DB/Entity thì dùng @PrePersist/@PreUpdate; tạm thời
				// xử lý đơn giản
				category.setCreateDate(categoryDto.getCreateDate());
				category.setUpdateDate(categoryDto.getUpdateDate());

				// Parent category: nhận từ select ("" -> null)
				if (categoryDto.getCategoryId() != null &&  categoryDto.getCategoryId() != 0) {
					category.setParentCategory(crp.getReferenceById(categoryDto.getCategoryId()));
				} else {
					category.setParentCategory(null);
				}
		        if(categoryDto.getCreateById() != null && categoryDto.getCreateById() != 0) {
		        	User creator =urp.getReferenceById(categoryDto.getCreateById());
		        	category.setCreateBy(creator);
		        }else {
		        	category.setCreateBy(null);
		        }
				
				return crp.save(category);
			}
		   public Category update(Integer id,CategoryDto categoryDto) {
			   Category category = findById(id);
			   category.setName(categoryDto.getName());
			   category.setDescription(categoryDto.getDescription());
			   category.setStatus(categoryDto.getStatus());
			   category.setCreateDate(categoryDto.getCreateDate());
			   category.setUpdateDate(categoryDto.getUpdateDate());
			   
			   if(categoryDto.getCategoryId() != null && categoryDto.getCategoryId() != 0) {
				   category.setParentCategory(crp.getReferenceById(categoryDto.getCategoryId()));
			   }else {
				   category.setParentCategory(null);
			   }
			   
			   if(categoryDto.getCreateById() != null && categoryDto.getCreateById() != 0) {
				   category.setCreateBy(urp.getReferenceById(categoryDto.getCreateById()));
			   }
			   if(categoryDto.getUpdateById() != null && categoryDto.getUpdateById() != 0) {
				   category.setUpdateBy(urp.getReferenceById(categoryDto.getUpdateById()));
			   }
			   return crp.save(category);
		   }
		   public void delete(Integer id) {
			   crp.deleteById(id);
		   }
		   public void inactive(Integer id) {
			   Category category= findById(id);
			   if(category == null) {
				   return;
			   }
			   category.setStatus(false);
			   crp.save(category);
		   }
}
