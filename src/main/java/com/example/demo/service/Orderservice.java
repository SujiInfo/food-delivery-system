package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class Orderservice {

    @Autowired
    private Orderrepository orderRepo;

    @Autowired
    private Deliveryrepository deliveryRepo;

    @Autowired
    private Delivery_agentrepository agentRepo;

    // PLACE ORDER + AUTO ASSIGN AGENT
    public Order placeOrder(Order order) {

        order.setStatus("ASSIGNED");
        order.setOrderTime(LocalDateTime.now());

        Order savedOrder = orderRepo.save(order);

        // FIND AVAILABLE AGENT
        Delivery_agent agent = agentRepo.findByAvailabilityStatus("AVAILABLE")
                .stream()
                .findFirst()
                .orElse(null);

        if (agent != null) {

            agent.setAvailabilityStatus("BUSY");
            agent.setActiveOrders(agent.getActiveOrders() + 1);
            agentRepo.save(agent);

            // CREATE DELIVERY ENTRY
            Delivery delivery = new Delivery();
            delivery.setOrder(savedOrder);
            delivery.setAgent(agent);
            delivery.setPickupTime(LocalDateTime.now());

            deliveryRepo.save(delivery);
        }

        return savedOrder;
    }
}
