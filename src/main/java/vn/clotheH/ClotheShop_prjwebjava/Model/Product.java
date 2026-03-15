package vn.clotheH.ClotheShop_prjwebjava.Model;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;
@Entity
@Table(name="tbl_product")
public class Product {
	   @Id
	   @GeneratedValue(strategy = GenerationType.IDENTITY)
	   @Column(name="id")
	   private Integer id;
	   
	   @Column(name="name" ,nullable=false, unique=true)
	   private String name;
	   
	   @Column(name="avatar")
	   private String avatar;
	   
	   @Column(name="price")
	   private BigDecimal price;
	   
	   @Column(name="sale_price")
	   private BigDecimal saleprice;
	   
	   @Column(name="is_hot")
	   private Boolean isHot=Boolean.FALSE;
	   
	   @DateTimeFormat(pattern= "YYYY-MM-dd")
	   @Column(name="create_date")
	   private LocalDate createDate;
	   
	   @DateTimeFormat(pattern= "YYYY-MM-dd")
	   @Column(name="update_date")
	   private LocalDate updateDate;
	   
	   @Column(name="short_description", nullable = true)
	   private String shortDescription;
	   
	   @Column(name="detail_description", nullable = true)
	   private String detailDescription;
	   
	   @Column(name="seo", nullable = true)
	   private String seo;
	   
	   @Column(name="brand", nullable = true)
	   private String brand;
	   
	   @Column(name="size", nullable = true)
	   private String size;
	   
	   @Column(name="status")
	   private Boolean status=Boolean.TRUE;
	   
	   @ManyToOne(fetch= FetchType.EAGER)
	   @JoinColumn(name="category_id",referencedColumnName = "id")
	   private Category category;
	// ---------Mapping one-to-many: tbl_product-to-tbl_product_image-----------
		@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, mappedBy = "product")
		private List<ProductImage> productImages = new ArrayList<ProductImage>();
		
		@ManyToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "create_by", referencedColumnName = "id") // cột khóa ngoại
		private User createBy;
			
	    @ManyToOne(fetch = FetchType.EAGER)
		@JoinColumn(name = "update_by", referencedColumnName = "id") // cột khóa ngoại
		private User updateBy;
	    

		// Methods add and remove elements in relational product list
		public void addRelationalProductImage(ProductImage productImage) {
			productImages.add(productImage);
			productImage.setProduct(this);
		}

		public void removeRelationalProductImage(ProductImage productImage) {
			productImages.remove(productImage);
			productImage.setProduct(this);
		}

		public Product(Integer id, String name, String avatar, BigDecimal price, BigDecimal saleprice, Boolean isHot,
				LocalDate createDate, LocalDate updateDate, String shortDescription, String detailDescription,
				String seo, String brand, String size, Boolean status, Category category,
				List<ProductImage> productImages, User createBy, User updateBy) {
			super();
			this.id = id;
			this.name = name;
			this.avatar = avatar;
			this.price = price;
			this.saleprice = saleprice;
			this.isHot = isHot;
			this.createDate = createDate;
			this.updateDate = updateDate;
			this.shortDescription = shortDescription;
			this.detailDescription = detailDescription;
			this.seo = seo;
			this.brand = brand;
			this.size = size;
			this.status = status;
			this.category = category;
			this.productImages = productImages;
			this.createBy = createBy;
			this.updateBy = updateBy;
		}

		public Product() {
			super();
		}

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getAvatar() {
			return avatar;
		}

		public void setAvatar(String avatar) {
			this.avatar = avatar;
		}

		public BigDecimal getPrice() {
			return price;
		}

		public void setPrice(BigDecimal price) {
			this.price = price;
		}

		public BigDecimal getSaleprice() {
			return saleprice;
		}

		public void setSaleprice(BigDecimal saleprice) {
			this.saleprice = saleprice;
		}

		public Boolean getIsHot() {
			return isHot;
		}

		public void setIsHot(Boolean isHot) {
			this.isHot = isHot;
		}

		public LocalDate getCreateDate() {
			return createDate;
		}

		public void setCreateDate(LocalDate createDate) {
			this.createDate = createDate;
		}

		public LocalDate getUpdateDate() {
			return updateDate;
		}

		public void setUpdateDate(LocalDate updateDate) {
			this.updateDate = updateDate;
		}

		public String getShortDescription() {
			return shortDescription;
		}

		public void setShortDescription(String shortDescription) {
			this.shortDescription = shortDescription;
		}

		public String getDetailDescription() {
			return detailDescription;
		}

		public void setDetailDescription(String detailDescription) {
			this.detailDescription = detailDescription;
		}

		public String getSeo() {
			return seo;
		}

		public void setSeo(String seo) {
			this.seo = seo;
		}

		public String getBrand() {
			return brand;
		}

		public void setBrand(String brand) {
			this.brand = brand;
		}

		public String getSize() {
			return size;
		}

		public void setSize(String size) {
			this.size = size;
		}

		public Boolean getStatus() {
			return status;
		}

		public void setStatus(Boolean status) {
			this.status = status;
		}

		public Category getCategory() {
			return category;
		}

		public void setCategory(Category category) {
			this.category = category;
		}

		public List<ProductImage> getProductImages() {
			return productImages;
		}

		public void setProductImages(List<ProductImage> productImages) {
			this.productImages = productImages;
		}

		public User getCreateBy() {
			return createBy;
		}

		public void setCreateBy(User createBy) {
			this.createBy = createBy;
		}

		public User getUpdateBy() {
			return updateBy;
		}

		public void setUpdateBy(User updateBy) {
			this.updateBy = updateBy;
		}

		
		
		
	    
}
