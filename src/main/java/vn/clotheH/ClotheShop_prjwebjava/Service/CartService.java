package vn.clotheH.ClotheShop_prjwebjava.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.servlet.http.HttpSession;
import vn.clotheH.ClotheShop_prjwebjava.Controller.BaseController;
import vn.clotheH.ClotheShop_prjwebjava.Dto.CartItemNoLogin;
import vn.clotheH.ClotheShop_prjwebjava.Dto.cartNoLogin;
import vn.clotheH.ClotheShop_prjwebjava.Model.Cart;
import vn.clotheH.ClotheShop_prjwebjava.Model.CartProduct;
import vn.clotheH.ClotheShop_prjwebjava.Model.FlashSale;
import vn.clotheH.ClotheShop_prjwebjava.Model.Product;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;
import vn.clotheH.ClotheShop_prjwebjava.Repository.CartProductRepository;
import vn.clotheH.ClotheShop_prjwebjava.Repository.CartRepository;
import vn.clotheH.ClotheShop_prjwebjava.Repository.ProductRepository;

@Service
public class CartService extends BaseController{

    private final CartRepository cartRepo;

    private final CartProductRepository cartProductRepo;

    private final ProductRepository productRepo;
    
    
    public CartService(CartRepository cartRepo, CartProductRepository cartProductRepo, ProductRepository productRepo) {
		super();
		this.cartRepo = cartRepo;
		this.cartProductRepo = cartProductRepo;
		this.productRepo = productRepo;
	}

	public Cart getCart(User user) {
        return cartRepo.findByUser(user)
                .orElseGet(() -> {
                    Cart c = new Cart();
                    c.setUser(user);
                    return cartRepo.save(c);
                });
    }

    public void addToCart(User user, Integer productId, int qty) {
        Cart cart = getCart(user);
        Product product = productRepo.findById(productId).orElse(null);

        CartProduct item = cartProductRepo.findByCartAndProduct(cart, product)
                .orElse(null);

        if(item == null){
            CartProduct newItem = new CartProduct();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(qty);
            newItem.setCreateDate(LocalDate.now());
            cartProductRepo.save(newItem);
        }else{
            item.setQuantity(item.getQuantity() + qty);
            item.setUpdateDate(LocalDate.now());
            cartProductRepo.save(item);
        }
    }
    public void addToCartWithFlashSale(User user, Integer productId,FlashSale flash_sale, int qty) {
        Cart cart = getCart(user);
        Product product = productRepo.findById(productId).orElse(null);
        CartProduct item = cartProductRepo.findByCartAndProduct(cart, product)
                .orElse(null);
        product.setPrice(flash_sale.getSalePrice());
        if(item == null){
            CartProduct newItem = new CartProduct();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(qty);
            newItem.setCreateDate(LocalDate.now());
            cart.addRelationalCartProduct(newItem);
            cartRepo.save(cart);
        }else{
            item.setQuantity(item.getQuantity() + qty);
            item.setUpdateDate(LocalDate.now());
            cart.addRelationalCartProduct(item);
            cartRepo.save(cart);
        }
    }
    public void updateQty(Integer itemId, int qty){
        CartProduct item = cartProductRepo.findById(itemId).orElse(null);
        item.setQuantity(qty);
        cartProductRepo.save(item);
    }
    public void updateSaleProduct(Integer product_sale_Id,User user,BigDecimal oldPrice){
    	Cart cart = getCart(user);
    	Product product_sale= productRepo.findById(product_sale_Id).orElse(null);
        CartProduct item = cartProductRepo.findByCartAndProduct(cart, product_sale).orElse(null);        item.getProduct().setPrice(oldPrice);
        cartProductRepo.save(item);
    }
    public void updateSaleProductNologin(Integer product_sale_Id,HttpSession session,BigDecimal oldPrice){
    	cartNoLogin cart = getCarts(session);
    	Product product_sale= productRepo.findById(product_sale_Id).orElse(null);
        CartItemNoLogin item= cart.getItems().get(cart.findById(product_sale_Id));
        item.setPrice(oldPrice);
    }
    public CartProduct findByProductAndCart(Product product,Cart cart) {
    	return cartProductRepo.findByCartAndProduct(cart, product).orElse(null);
    }

    public void remove(Integer itemId,User user){
    	CartProduct item = cartProductRepo.findById(itemId).orElse(null);
    	Cart cart = getCart(user);
    	cart.getCartproducts().remove(item);
    	cartRepo.save(cart);
    	cartProductRepo.deleteById(itemId);
    }
    @Transactional
    public void clearCart(User user){
        Cart cart = getCart(user);
        cart.getCartproducts().clear();   // JPA sẽ tự DELETE hết
        cartRepo.save(cart);
    }

}
