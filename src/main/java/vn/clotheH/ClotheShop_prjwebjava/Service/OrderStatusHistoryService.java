package vn.clotheH.ClotheShop_prjwebjava.Service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.clotheH.ClotheShop_prjwebjava.Model.OrderStatusHistory;
import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrder;
import vn.clotheH.ClotheShop_prjwebjava.Repository.OrderStatusHistoryRepository;
import vn.clotheH.ClotheShop_prjwebjava.Repository.SaleOrderRepository;

@Service
public class OrderStatusHistoryService {
	@Autowired
    private OrderStatusHistoryRepository repo;
	
	@Autowired
	private SaleOrderRepository saleOrderRepo;

    public String getCurrentStatus(Integer orderId) {

        OrderStatusHistory latest =
            repo.findTopByOrderIdOrderByCreateDateDesc(orderId);

        if (latest != null) {
            return latest.getName();
        }

        return "Chờ xác nhận"; // default
    }


    public void saveNewStatus(SaleOrder order, String statusName) {

        OrderStatusHistory h = new OrderStatusHistory();
        h.setId(null);
        h.setOrder(order);
        h.setName(statusName);
        h.setStatus(true);
        h.setCreateDate(LocalDateTime.now());
        order.addRelationalOrderStatusHistory(h);
        saleOrderRepo.save(order);
    }
}
