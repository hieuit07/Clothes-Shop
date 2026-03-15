package vn.clotheH.ClotheShop_prjwebjava.Dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.DecimalMin;


public class ProductDto {
	   
	   private String name;
	   
	   private String avatar;
    
	   @DecimalMin(value = "0.00")
	   private BigDecimal price;
    
	   @DecimalMin(value = "0.00")
	   private BigDecimal saleprice;

	   private Boolean isHot=Boolean.FALSE;
	   
	   @DateTimeFormat(pattern= "YYYY-MM-dd")
	   private LocalDate createDate;
	   
	   @DateTimeFormat(pattern= "YYYY-MM-dd")
	   private LocalDate updateDate;
	   
	   private String shortDescription;
	   
	   private String detailDescription;
	   
	   private String seo;
	   
	   private Boolean status=Boolean.TRUE;
	   
	   private Integer categoryId;
	   private Integer createById;
	   private Integer updateById;
	   public ProductDto(String name, String avatar, BigDecimal price, BigDecimal saleprice, Boolean isHot,
			LocalDate createDate, LocalDate updateDate, String shortDescription, String detailDescription, String seo,
			Boolean status, Integer categoryId, Integer createById, Integer updateById) {
		super();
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
		this.status = status;
		this.categoryId = categoryId;
		this.createById = createById;
		this.updateById = updateById;
	   }
	   public ProductDto() {
		super();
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
	   public Boolean getStatus() {
		   return status;
	   }
	   public void setStatus(Boolean status) {
		   this.status = status;
	   }
	   public Integer getCategoryId() {
		   return categoryId;
	   }
	   public void setCategoryId(Integer categoryId) {
		   this.categoryId = categoryId;
	   }
	   public Integer getCreateById() {
		   return createById;
	   }
	   public void setCreateById(Integer createById) {
		   this.createById = createById;
	   }
	   public Integer getUpdateById() {
		   return updateById;
	   }
	   public void setUpdateById(Integer updateById) {
		   this.updateById = updateById;
	   }
	   
}