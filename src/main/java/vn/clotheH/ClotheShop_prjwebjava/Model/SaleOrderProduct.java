package vn.clotheH.ClotheShop_prjwebjava.Model;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;

@Entity
@Table(name = "tbl_sale_order_product")
public class SaleOrderProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "quantity")
    private Integer quantity;
    
    @Column(name = "price")
    private BigDecimal price;
    
    @Column(name = "status")
    private Boolean status=Boolean.TRUE;
    
    @Column(name = "description")
    private String description;
    
    @DateTimeFormat(pattern= "YYYY-MM-dd")
	@Column(name="create_date")
    private LocalDate createDate;
	   
	@DateTimeFormat(pattern= "YYYY-MM-dd")
    @Column(name="update_date")
	private LocalDate updateDate;
    
	@Column(name="name")
	private String name;
	
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sale_order_id",referencedColumnName = "id")
    private SaleOrder saleOrder;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "product_id",referencedColumnName = "id")
    private Product product;
    
    @ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "create_by", referencedColumnName = "id") // cột khóa ngoại
	private User createBy;
		
    @ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "update_by", referencedColumnName = "id") // cột khóa ngoại
	private User updateBy;

	public SaleOrderProduct(Integer id, Integer quantity, BigDecimal price, Boolean status, String description,
			LocalDate createDate, LocalDate updateDate, String name, SaleOrder saleOrder, Product product,
			User createBy, User updateBy) {
		super();
		this.id = id;
		this.quantity = quantity;
		this.price = price;
		this.status = status;
		this.description = description;
		this.createDate = createDate;
		this.updateDate = updateDate;
		this.name = name;
		this.saleOrder = saleOrder;
		this.product = product;
		this.createBy = createBy;
		this.updateBy = updateBy;
	}

	public SaleOrderProduct() {
		super();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public SaleOrder getSaleOrder() {
		return saleOrder;
	}

	public void setSaleOrder(SaleOrder saleOrder) {
		this.saleOrder = saleOrder;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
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

