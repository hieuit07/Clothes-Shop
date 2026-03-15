package vn.clotheH.ClotheShop_prjwebjava.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import vn.clotheH.ClotheShop_prjwebjava.Model.OrderStatus;
import vn.clotheH.ClotheShop_prjwebjava.Repository.OrderStatusRepository;

@Service
public class OrderStatusService {
   private final OrderStatusRepository ors;
   
   public OrderStatusService(OrderStatusRepository ors) {
	super();
	this.ors = ors;
}  
   public List<OrderStatus> findAll(){
	   return ors.findAll();
   }

   public OrderStatus findByName(String name) {
	   return ors.findByName(name);
   }
}

