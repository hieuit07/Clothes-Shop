package vn.clotheH.ClotheShop_prjwebjava.Dto;

import java.math.BigDecimal;

public class CartItemNoLogin {
	private Integer productId;
    private String name;
    private int quantity;
    private BigDecimal price;
    private String avatar;
    
    public BigDecimal getTotalPrice() {
    	return this.price.multiply(new BigDecimal(this.quantity));
    }
    
    public void updateQuantity(int quantity) {
    	this.quantity= this.quantity + quantity;
    }

	public CartItemNoLogin(Integer productId, String name, int quantity, BigDecimal price, String avatar) {
		super();
		this.productId = productId;
		this.name = name;
		this.quantity = quantity;
		this.price = price;
		this.avatar = avatar;
	}

	public CartItemNoLogin() {
		super();
	}

	public Integer getProductId() {
		return productId;
	}

	public void setProductId(Integer productId) {
		this.productId = productId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public String getAvatar() {
		return avatar;
	}

	public void setAvatar(String avatar) {
		this.avatar = avatar;
	}

	
}
