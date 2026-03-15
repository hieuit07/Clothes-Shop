package vn.clotheH.ClotheShop_prjwebjava.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import vn.clotheH.ClotheShop_prjwebjava.Model.OrderStatus;


public interface OrderStatusRepository extends JpaRepository<OrderStatus, Integer>{
    public OrderStatus findByName(String name);
    public List<OrderStatus> findAll();
}
