package vn.clotheH.ClotheShop_prjwebjava.Model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "tbl_cart")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @OneToOne
    @JoinColumn(name = "user_id",referencedColumnName = "id")
    private User user;

	@OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, fetch = FetchType.EAGER,orphanRemoval = true)
    private List<CartProduct> cartproducts = new ArrayList<>();
	
	// Methods add and remove elements in relational product list
	public void addRelationalCartProduct(CartProduct cartproduct) {
				cartproducts.add(cartproduct);
				cartproduct.setCart(this);
	}

	public void removeRelationalCartProduct(CartProduct cartproduct) {
				cartproducts.remove(cartproduct);
				cartproduct.setCart(this);
	}

	public Cart(Integer id, User user, List<CartProduct> cartproducts) {
				super();
				this.id = id;
				this.user = user;
				this.cartproducts = cartproducts;
	}

	public Cart() {
				super();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<CartProduct> getCartproducts() {
		return cartproducts;
	}

	public void setCartproducts(List<CartProduct> cartproducts) {
		this.cartproducts = cartproducts;
	}

    
	
	
    
}
