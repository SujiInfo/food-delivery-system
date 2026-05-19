package com.example.demo.controller;

import com.example.demo.model.Customer;
import com.example.demo.service.Customerservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class Customercontroller {

    @Autowired
    private Customerservice service;

    @PostMapping
    public Customer add(@RequestBody Customer c) {
        return service.save(c);
    }

    @GetMapping
    public Object getAll() {
        return service.getAll();
    }
}
