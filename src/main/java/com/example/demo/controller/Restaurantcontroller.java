package com.example.demo.controller;

import com.example.demo.model.Restaurant;
import com.example.demo.service.Restaurantservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/restaurants")
public class Restaurantcontroller {

    @Autowired
    private Restaurantservice service;

    @PostMapping
    public Restaurant add(@RequestBody Restaurant r) {
        return service.save(r);
    }

    @GetMapping
    public Object getAll() {
        return service.getAll();
    }
}
