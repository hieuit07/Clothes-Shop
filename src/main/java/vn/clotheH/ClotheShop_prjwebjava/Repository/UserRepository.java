package vn.clotheH.ClotheShop_prjwebjava.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import vn.clotheH.ClotheShop_prjwebjava.Model.User;


public interface UserRepository extends  JpaRepository<User, Integer>{
	Boolean existsByUsername(String username);
	Optional<User> findById(Integer id);
	Optional<User> findByEmail(String email);
	boolean existsByEmail(String email);

    Optional<User> findByUsername(String username);
    Optional<User> findByResetToken(String resetToken);
    
    @Query("SELECT COUNT(u) FROM User u")
    Long countUsers();
}
