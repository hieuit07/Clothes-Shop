package vn.clotheH.ClotheShop_prjwebjava.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrder;
import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrderProduct;

public interface SaleOrderProductRepository extends JpaRepository<SaleOrderProduct, Integer> {

   List<SaleOrderProduct> findBySaleOrder(SaleOrder saleOrder);
   @Query("""
	        SELECT d.name, SUM(d.quantity)
	        FROM SaleOrderProduct d
	        WHERE d.status = true
	        GROUP BY d.name
	        ORDER BY SUM(d.quantity) DESC
	    """)
	    List<Object[]> topSellingProducts();
}
