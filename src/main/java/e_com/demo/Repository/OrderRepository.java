package e_com.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import e_com.demo.Entity.Order;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long>{
    List<Order> findByUserId(Long userId);
}
