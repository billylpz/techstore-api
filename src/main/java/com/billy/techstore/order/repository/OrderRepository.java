package com.billy.techstore.order.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.billy.techstore.order.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    @Query("select o from Order o join fetch o.user u where u.id=:id order by o.id desc")
    Page<Order> findAllPageByUserId(Long id, Pageable pageable);
}
