package vn.clotheH.ClotheShop_prjwebjava.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import vn.clotheH.ClotheShop_prjwebjava.Model.ProductImage;


public interface ProductImageRepository extends JpaRepository<ProductImage, Integer>,JpaSpecificationExecutor<ProductImage>{
	List<ProductImage> findAllByProductId(Integer productId);

}
