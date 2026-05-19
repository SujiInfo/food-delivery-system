package com.example.demo.repository;

import com.example.demo.model.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface Deliveryrepository extends JpaRepository<Delivery, Long> {

    // Find delivery by order id
    @Query("SELECT d FROM Delivery d WHERE d.order.id = :orderId")
    Delivery findByOrderId(@Param("orderId") Long orderId);
}