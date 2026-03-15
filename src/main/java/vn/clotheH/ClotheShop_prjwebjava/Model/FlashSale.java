package vn.clotheH.ClotheShop_prjwebjava.Model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "tbl_flash_sale")
public class FlashSale {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "id")
	    private Integer id;

	    // Sản phẩm được sale
	    @ManyToOne
	    @JoinColumn(name = "product_id",referencedColumnName = "id")
	    private Product product;

	    // Giá gốc
	    @Column(name = "originalprice")
	    private BigDecimal originalPrice;

	    // Giá sau khi giảm
	    @Column(name = "saleprice")
	    private BigDecimal salePrice;

	    // Số lượng sale
	    @Column(name = "quantity")
	    private Integer quantity;

	    // Đã bán
	    @Column(name = "sold")
	    private Integer sold = 0;

	    // Thời gian bắt đầu
	    @Column(name = "starttime")
	    private LocalDateTime startTime;

	    // Thời gian kết thúc
	    @Column(name = "endtime")
	    private LocalDateTime endTime;
    
	    // Trạng thái
	    @Column(name = "status")
	    private Boolean status = true;
        
	    @Version
	    private Integer version;

		public FlashSale(Integer id, Product product, BigDecimal originalPrice, BigDecimal salePrice, Integer quantity,
				Integer sold, LocalDateTime startTime, LocalDateTime endTime, Boolean status, Integer version) {
			super();
			this.id = id;
			this.product = product;
			this.originalPrice = originalPrice;
			this.salePrice = salePrice;
			this.quantity = quantity;
			this.sold = sold;
			this.startTime = startTime;
			this.endTime = endTime;
			this.status = status;
			this.version = version;
		}

		public FlashSale() {
			super();
		}

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public Product getProduct() {
			return product;
		}

		public void setProduct(Product product) {
			this.product = product;
		}

		public BigDecimal getOriginalPrice() {
			return originalPrice;
		}

		public void setOriginalPrice(BigDecimal originalPrice) {
			this.originalPrice = originalPrice;
		}

		public BigDecimal getSalePrice() {
			return salePrice;
		}

		public void setSalePrice(BigDecimal salePrice) {
			this.salePrice = salePrice;
		}

		public Integer getQuantity() {
			return quantity;
		}

		public void setQuantity(Integer quantity) {
			this.quantity = quantity;
		}

		public Integer getSold() {
			return sold;
		}

		public void setSold(Integer sold) {
			this.sold = sold;
		}

		public LocalDateTime getStartTime() {
			return startTime;
		}

		public void setStartTime(LocalDateTime startTime) {
			this.startTime = startTime;
		}

		public LocalDateTime getEndTime() {
			return endTime;
		}

		public void setEndTime(LocalDateTime endTime) {
			this.endTime = endTime;
		}

		public Boolean getStatus() {
			return status;
		}

		public void setStatus(Boolean status) {
			this.status = status;
		}

		public Integer getVersion() {
			return version;
		}

		public void setVersion(Integer version) {
			this.version = version;
		}

		

		
}
