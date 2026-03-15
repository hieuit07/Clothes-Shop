package vn.clotheH.ClotheShop_prjwebjava;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import vn.clotheH.ClotheShop_prjwebjava.Model.SaleOrder;
import vn.clotheH.ClotheShop_prjwebjava.Service.SaleOrderService;

@Controller
public class OrderTrackingController {
   @Autowired
   private SaleOrderService saleOrderSer;
   
   
}
