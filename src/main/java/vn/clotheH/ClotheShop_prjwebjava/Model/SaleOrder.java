package vn.clotheH.ClotheShop_prjwebjava.Model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;


@Entity
@Table(name = "tbl_sale_order")
public class SaleOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "code")
    private String code;

    @Column(name = "total")
    private BigDecimal total;

    @Column(name = "customer_name", length = 300)
    private String customerName;

    @Column(name = "customer_mobile", length = 120)
    private String customerMobile;

    @Column(name = "customer_email", length = 120)
    private String customerEmail;

    @Column(name = "customer_address", length = 300)
    private String customerAddress;
    
    @DateTimeFormat(pattern= "YYYY-MM-dd")
    @Column(name = "create_date")
    private LocalDate createDate;
    
    @DateTimeFormat(pattern= "YYYY-MM-dd")
    @Column(name = "update_date")
    private LocalDate updateDate;

    @Column(name = "status")
    private Boolean status=Boolean.TRUE;

    @Column(name = "delivery_date")
    private LocalDate deliveryDate;
    
    @Column(name = "paymentmethod")
    private String paymentMethod;
    
    @Column(length = 500)
    private String description;
    
    @ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "create_by", referencedColumnName = "id") // cột khóa ngoại
	private User createBy;
		
    @ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "update_by", referencedColumnName = "id") // cột khóa ngoại
	private User updateBy;
    
    @ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "user_id", referencedColumnName = "id") 
	private User userCreate;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "order_status", referencedColumnName = "id") 
    private OrderStatus orderstatus;
    
    @OneToMany(cascade = CascadeType.ALL,fetch = FetchType.LAZY,mappedBy = "saleOrder")
    private List<SaleOrderProduct> saleOrderProducts= new ArrayList<SaleOrderProduct>();
    
    public void addRelationalSaleOrderProduct(SaleOrderProduct saleOrderProduct) {
    	saleOrderProducts.add(saleOrderProduct);
    	saleOrderProduct.setSaleOrder(this);
    }
    
    public void removeRelationalSaleOrderProduct(SaleOrderProduct saleOrderProduct) {
    	saleOrderProducts.remove(saleOrderProduct);
    	saleOrderProduct.setSaleOrder(this);
    }
    
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderStatusHistory> histories=  new ArrayList<OrderStatusHistory>();
    
    public void addRelationalOrderStatusHistory(OrderStatusHistory OrderStatusHistory) {
    	histories.add(OrderStatusHistory);
    	OrderStatusHistory.setOrder(this);
    }
    
    public void removeRelationalOrderStatusHistory(OrderStatusHistory OrderStatusHistory) {
    	histories.remove(OrderStatusHistory);
    	OrderStatusHistory.setOrder(this);
    }
	public SaleOrder(Integer id, String code, BigDecimal total, String customerName, String customerMobile,
			String customerEmail, String customerAddress, LocalDate createDate, LocalDate updateDate, Boolean status,
			LocalDate deliveryDate, String paymentMethod, String description, User createBy, User updateBy,
			User userCreate, OrderStatus orderstatus, List<SaleOrderProduct> saleOrderProducts,
			List<OrderStatusHistory> histories) {
		super();
		this.id = id;
		this.code = code;
		this.total = total;
		this.customerName = customerName;
		this.customerMobile = customerMobile;
		this.customerEmail = customerEmail;
		this.customerAddress = customerAddress;
		this.createDate = createDate;
		this.updateDate = updateDate;
		this.status = status;
		this.deliveryDate = deliveryDate;
		this.paymentMethod = paymentMethod;
		this.description = description;
		this.createBy = createBy;
		this.updateBy = updateBy;
		this.userCreate = userCreate;
		this.orderstatus = orderstatus;
		this.saleOrderProducts = saleOrderProducts;
		this.histories = histories;
	}

	public SaleOrder() {
		super();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public BigDecimal getTotal() {
		return total;
	}

	public void setTotal(BigDecimal total) {
		this.total = total;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerMobile() {
		return customerMobile;
	}

	public void setCustomerMobile(String customerMobile) {
		this.customerMobile = customerMobile;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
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

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public LocalDate getDeliveryDate() {
		return deliveryDate;
	}

	public void setDeliveryDate(LocalDate deliveryDate) {
		this.deliveryDate = deliveryDate;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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

	public User getUserCreate() {
		return userCreate;
	}

	public void setUserCreate(User userCreate) {
		this.userCreate = userCreate;
	}

	public OrderStatus getOrderstatus() {
		return orderstatus;
	}

	public void setOrderstatus(OrderStatus orderstatus) {
		this.orderstatus = orderstatus;
	}

	public List<SaleOrderProduct> getSaleOrderProducts() {
		return saleOrderProducts;
	}

	public void setSaleOrderProducts(List<SaleOrderProduct> saleOrderProducts) {
		this.saleOrderProducts = saleOrderProducts;
	}

	public List<OrderStatusHistory> getHistories() {
		return histories;
	}

	public void setHistories(List<OrderStatusHistory> histories) {
		this.histories = histories;
	}

    
	
}
