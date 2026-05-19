package com.example.demo.controller;

import com.example.demo.model.Order;
import com.example.demo.service.Orderservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class Ordercontroller {

    @Autowired
    private Orderservice service;

    @PostMapping
    public Order placeOrder(@RequestBody Order order) {
        return service.placeOrder(order);
    }

    @GetMapping
    public List<Order> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}/deliver")
    public String markDelivered(@PathVariable Long id) {
        service.markDelivered(id);
        return "Order Delivered";
    }
}