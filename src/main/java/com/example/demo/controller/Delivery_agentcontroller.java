package com.example.demo.controller;

import com.example.demo.model.Delivery_agent;
import com.example.demo.service.Delivery_agentservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/agents")
public class Delivery_agentcontroller {

    @Autowired
    private Delivery_agentservice service;

    @PostMapping
    public Delivery_agent add(@RequestBody Delivery_agent a) {
        return service.save(a);
    }

    @GetMapping("/available")
    public Object available() {
        return service.getAvailable();
    }
}

