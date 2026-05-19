package com.example.demo.service;

import com.example.demo.model.Delivery;
import com.example.demo.model.Delivery_agent;
import com.example.demo.model.Order;
import com.example.demo.repository.Delivery_agentrepository;
import com.example.demo.repository.Deliveryrepository;
import com.example.demo.repository.Orderrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class Orderservice {

    @Autowired
    private Orderrepository orderRepo;

    @Autowired
    private Delivery_agentrepository agentRepo;

    @Autowired
    private Deliveryrepository deliveryRepo;

    public Order placeOrder(Order order) {

        order.setOrderTime(LocalDateTime.now());
        order.setStatus("PLACED");

        Order savedOrder = orderRepo.save(order);

        List<Delivery_agent> agents =
                agentRepo.findByAvailabilityStatus("AVAILABLE");

        if (!agents.isEmpty()) {

            Delivery_agent agent = agents.get(0);

            agent.setAvailabilityStatus("BUSY");
            agent.setActiveOrders(1);

            agentRepo.save(agent);

            savedOrder.setStatus("ASSIGNED");
            orderRepo.save(savedOrder);

            Delivery delivery = new Delivery();

            delivery.setOrderId(savedOrder.getId());
            delivery.setAgentId(agent.getId());
            delivery.setPickupTime(LocalDateTime.now());
            delivery.setDelayMinutes(0);

            deliveryRepo.save(delivery);
        }

        return savedOrder;
    }

    public List<Order> getAll() {
        return orderRepo.findAll();
    }

    public void markDelivered(Long id) {

        Order order = orderRepo.findById(id).orElse(null);

        if (order != null) {

            order.setStatus("DELIVERED");

            orderRepo.save(order);
        }
    }
}