package com.example.demo.service;

import com.example.demo.model.Customer;
import com.example.demo.repository.Customerrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Customerservice {

    @Autowired
    private Customerrepository repo;

    public Customer save(Customer c) {
        return repo.save(c);
    }

    public List<Customer> getAll() {
        return repo.findAll();
    }
}