package com.example.demo.controller;

import com.example.demo.model.Orders;
import com.example.demo.service.Orderservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class Ordercontroller {

    @Autowired
    private Orderservice service;

    @PostMapping
    public Orders place(@RequestBody Orders order) {
        return service.placeOrder(order);
    }
}
