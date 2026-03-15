package vn.clotheH.ClotheShop_prjwebjava.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import vn.clotheH.ClotheShop_prjwebjava.Model.Comment;


public interface CommentRepository extends JpaRepository<Comment, Integer>,JpaSpecificationExecutor<Comment> {
	 List<Comment> findByProductIdOrderByCreatedAtDesc(Integer productId);
	 Optional<Comment> findById(Integer id);
}
