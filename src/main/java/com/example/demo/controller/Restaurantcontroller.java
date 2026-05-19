package com.example.demo.controller;

import com.example.demo.model.Restaurant;
import com.example.demo.service.Restaurantservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurant")
public class Restaurantcontroller {

    @Autowired
    private Restaurantservice service;

    @PostMapping
    public Restaurant save(@RequestBody Restaurant r) {
        return service.save(r);
    }

    @GetMapping
    public List<Restaurant> getAll() {
        return service.getAll();
    }
}