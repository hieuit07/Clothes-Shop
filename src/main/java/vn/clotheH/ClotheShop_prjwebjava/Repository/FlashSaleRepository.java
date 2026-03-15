package vn.clotheH.ClotheShop_prjwebjava.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import vn.clotheH.ClotheShop_prjwebjava.Model.FlashSale;

public interface FlashSaleRepository
extends JpaRepository<FlashSale, Integer> {

	@Query("""
	SELECT f FROM FlashSale f
	WHERE f.status = true
	AND :now BETWEEN f.startTime AND f.endTime
	AND f.sold < f.quantity
	""")
	List<FlashSale> findActive(LocalDateTime now);
	
	
	Optional<FlashSale> findById(Integer id);
}
