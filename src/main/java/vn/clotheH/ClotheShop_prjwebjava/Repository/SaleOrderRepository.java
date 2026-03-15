package vn.clotheH.ClotheShop_prjwebjava.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrder;
import vn.clotheH.ClotheShop_prjwebjava.Model.User;


public interface SaleOrderRepository extends JpaRepository<SaleOrder, Integer>,JpaSpecificationExecutor<SaleOrder>{
	   Optional<SaleOrder> findById(Integer id);
	   public List<SaleOrder> findAll();
	   Optional<SaleOrder> findByCode(String code);
	   List<SaleOrder> findByUserCreate(User userCreate);
	   
	   Optional<SaleOrder> findTopByUserCreateOrderByIdDesc(User userCreate);
	   
	  
	// Tổng doanh thu
	    @Query("SELECT COALESCE(SUM(o.total),0) FROM SaleOrder o WHERE o.status = true")
	    BigDecimal getTotalRevenue();

	    // Tổng số đơn hàng
	    @Query("SELECT COUNT(o) FROM SaleOrder o")
	    Long countOrders();

	    // Doanh thu theo tháng
	    @Query("""
	        SELECT MONTH(o.createDate), SUM(o.total)
	        FROM SaleOrder o
	        WHERE o.status = true
	        GROUP BY MONTH(o.createDate)
	        ORDER BY MONTH(o.createDate)
	    """)
	    List<Object[]> revenueByMonth();

	    // Số đơn theo tháng
	    @Query("""
	        SELECT MONTH(o.createDate), COUNT(o)
	        FROM SaleOrder o
	        GROUP BY MONTH(o.createDate)
	        ORDER BY MONTH(o.createDate)
	    """)
	    List<Object[]> ordersByMonth();
	    
	    @Query("""
	    	    SELECT DATE(o.createDate), COALESCE(SUM(o.total), 0)
	    	    FROM SaleOrder o
	    	    WHERE o.status = true
	    	    GROUP BY DATE(o.createDate)
	    	    ORDER BY DATE(o.createDate)
	    	""")
	    	List<Object[]> revenueByDay();
	}
