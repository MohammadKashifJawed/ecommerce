package com.kashif.ecommerce.repository;

import com.kashif.ecommerce.domain.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("SELECT o FROM Order o JOIN o.user u WHERE o.id= :orderId AND u.id=:userId")
    Order findByUserIdAndOrderId(Long userId, Long orderId);

    List<Order> findByUserId(Long userId);
}
