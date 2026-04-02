package com.ak.ecommerce.order_service.repo;

import com.ak.ecommerce.order_service.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<CustomerOrder, Long> {
    List<CustomerOrder> findAllByUserIdOrderByCreatedAtDesc(String userId);
}

