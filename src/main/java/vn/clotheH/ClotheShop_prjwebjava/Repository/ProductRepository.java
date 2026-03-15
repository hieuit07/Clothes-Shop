package vn.clotheH.ClotheShop_prjwebjava.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import vn.clotheH.ClotheShop_prjwebjava.Model.Product;


public interface ProductRepository  extends JpaRepository<Product, Integer>,JpaSpecificationExecutor<Product>{
	    public Boolean existsByName(String name);
		Optional<Product> findByName(String name);
		Optional<Product> findById(Integer id);
	    Page<Product> findByStatusTrue(Pageable pageable);
	    Page<Product> findByNameContainingIgnoreCase(String keyword,Pageable pageable);
	    List<Product> findTop10ByOrderByCreateDateDesc();
	    
	    @Query("""
	    	    select distinct p.brand
	    	    from Product p
	    	""")
	    	List<String> findDistinctBrands();
	    
	    @Query("""
	    	    select distinct p.size
	    	    from Product p
	    	    where p.status = true
	    	""")
	    	List<String> findDistinctSizes();
	    List<Product> findByCategoryIdAndIdNot(Integer categoryId, Integer id);
	    
	    @Query("SELECT COUNT(p) FROM Product p")
	    Long countProducts();

}
