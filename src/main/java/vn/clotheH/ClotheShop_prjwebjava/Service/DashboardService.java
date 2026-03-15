package vn.clotheH.ClotheShop_prjwebjava.Service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.clotheH.ClotheShop_prjwebjava.Repository.ProductRepository;
import vn.clotheH.ClotheShop_prjwebjava.Repository.SaleOrderProductRepository;
import vn.clotheH.ClotheShop_prjwebjava.Repository.SaleOrderRepository;
import vn.clotheH.ClotheShop_prjwebjava.Repository.UserRepository;

@Service
public class DashboardService {

    @Autowired
    private SaleOrderRepository orderRepository;
    
    @Autowired
    private SaleOrderProductRepository saleOrderProductRepo;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    public Map<String, Object> getDashboardData() {
        Map<String, Object> data = new HashMap <>();

        data.put("totalRevenue", orderRepository.getTotalRevenue());
        data.put("totalOrders", orderRepository.countOrders());
        data.put("totalUsers", userRepository.countUsers());
        data.put("totalProducts", productRepository.countProducts());

        data.put("revenueByMonth", orderRepository.revenueByMonth());
        data.put("ordersByMonth", orderRepository.ordersByMonth());
        data.put("revenueByDay", orderRepository.revenueByDay());
        data.put("topSellingProducts", saleOrderProductRepo.topSellingProducts().stream().limit(5).toList());
        return data;
    }
}
