package com.example.demo.controller;

import com.example.demo.model.Delivery;
import com.example.demo.service.Deliveryservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/delivery")
public class Deliverycontroller {

    @Autowired
    private Deliveryservice deliveryService;

    // COMPLETE DELIVERY API
    @PutMapping("/complete/{orderId}")
    public Delivery completeDelivery(@PathVariable Long orderId) {
        return deliveryService.completeDelivery(orderId);
    }
}