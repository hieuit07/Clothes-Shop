package vn.clotheH.ClotheShop_prjwebjava.Model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_order_status_history")
public class OrderStatusHistory {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
    private Integer id;
    
    @Column(name = "status")
    private Boolean status=Boolean.TRUE;
    
    @Column(name = "note")
    private String note;
    
    @Column(name = "name")
    private String name;
    
    @Column(name = "update_date")
    private LocalDateTime updateDate;
    
    @Column(name = "create_date")
    private LocalDateTime createDate;
    
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sale_order_id",referencedColumnName = "id")
    private SaleOrder order;

	public OrderStatusHistory(Integer id, Boolean status, String note, String name, LocalDateTime updateDate,
			LocalDateTime createDate, SaleOrder order) {
		super();
		this.id = id;
		this.status = status;
		this.note = note;
		this.name = name;
		this.updateDate = updateDate;
		this.createDate = createDate;
		this.order = order;
	}

	public OrderStatusHistory() {
		super();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public LocalDateTime getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(LocalDateTime updateDate) {
		this.updateDate = updateDate;
	}

	public LocalDateTime getCreateDate() {
		return createDate;
	}

	public void setCreateDate(LocalDateTime createDate) {
		this.createDate = createDate;
	}

	public SaleOrder getOrder() {
		return order;
	}

	public void setOrder(SaleOrder order) {
		this.order = order;
	}
    
	
    
    
}
