package vn.clotheH.ClotheShop_prjwebjava.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import vn.clotheH.ClotheShop_prjwebjava.Model.Cart;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;

public interface CartRepository extends JpaRepository<Cart, Integer> {
    Optional<Cart> findByUser(User user);//lấy ra hàng chứa id của user dc truyền vào tham số
}
