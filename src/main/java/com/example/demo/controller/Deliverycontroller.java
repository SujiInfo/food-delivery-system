package com.example.demo.controller;

import com.example.demo.model.Delivery;
import com.example.demo.service.Deliveryservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/delivery")
public class Deliverycontroller {

    @Autowired
    private Deliveryservice service;

    @GetMapping
    public List<Delivery> getAll() {
        return service.getAll();
    }
}