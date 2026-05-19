package com.example.demo.controller;

import com.example.demo.model.Customer;
import com.example.demo.service.Customerservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class Customercontroller {

    @Autowired
    private Customerservice service;

    @PostMapping
    public Customer save(@RequestBody Customer c) {
        return service.save(c);
    }

    @GetMapping
    public List<Customer> getAll() {
        return service.getAll();
    }
}