package vn.clotheH.ClotheShop_prjwebjava.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import vn.clotheH.ClotheShop_prjwebjava.Model.OrderStatusHistory;
import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrder;

public interface OrderStatusHistoryRepository extends JpaRepository<OrderStatusHistory, Integer>{
	List<OrderStatusHistory> findByOrder(SaleOrder order);
	OrderStatusHistory findTopByOrderIdOrderByCreateDateDesc(Integer orderId);
	List<OrderStatusHistory> findByOrderIdOrderByCreateDateAsc(Integer orderId);

}
