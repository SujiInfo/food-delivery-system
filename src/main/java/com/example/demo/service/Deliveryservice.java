package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class Deliveryservice {

    @Autowired
    private Deliveryrepository deliveryRepo;

    @Autowired
    private Orderrepository orderRepo;

    @Autowired
    private Delivery_agentrepository agentRepo;

    // COMPLETE DELIVERY
    public Delivery completeDelivery(Long orderId) {

        // GET DELIVERY
        Delivery delivery = deliveryRepo.findByOrderId(orderId);

        if (delivery == null) {
            throw new RuntimeException("Delivery not found");
        }

        // SET DELIVERY TIME
        delivery.setDeliveryTime(LocalDateTime.now());

        // CALCULATE DELAY
        long delay = Duration.between(
                delivery.getPickupTime(),
                delivery.getDeliveryTime()
        ).toMinutes();

        delivery.setDelayMinutes(delay);

        deliveryRepo.save(delivery);

        // UPDATE ORDER
        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus("DELIVERED");
        orderRepo.save(order);

        // UPDATE AGENT
        Delivery_agent agent = delivery.getAgent();
        agent.setAvailabilityStatus("AVAILABLE");
        agent.setActiveOrders(0);
        agentRepo.save(agent);

        return delivery;
    }
}