package vn.clotheH.ClotheShop_prjwebjava.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import vn.clotheH.ClotheShop_prjwebjava.Model.Cart;
import vn.clotheH.ClotheShop_prjwebjava.Model.CartProduct;
import vn.clotheH.ClotheShop_prjwebjava.Model.Product;

public interface CartProductRepository extends JpaRepository<CartProduct, Integer> {
    Optional<CartProduct> findByCartAndProduct(Cart cart, Product product);//lấy ra hàng chứa id của sản phẩm dc truyền vào tham số và id của giỏ hàng dc truyền vào tham số.
    Optional<CartProduct> findByProduct(Product product);
}
