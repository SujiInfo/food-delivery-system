package com.example.demo.controller;

import com.example.demo.model.Delivery_agent;
import com.example.demo.service.Delivery_agentservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agent")
public class Delivery_agentcontroller {

    @Autowired
    private Delivery_agentservice service;

    @PostMapping
    public Delivery_agent save(@RequestBody Delivery_agent a) {
        return service.save(a);
    }

    @GetMapping
    public List<Delivery_agent> getAll() {
        return service.getAll();
    }
}
