package com.example.demo.service;

import com.example.demo.model.Delivery;
import com.example.demo.repository.Deliveryrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Deliveryservice {

    @Autowired
    private Deliveryrepository repo;

    public Delivery save(Delivery d) {
        return repo.save(d);
    }

    public List<Delivery> getAll() {
        return repo.findAll();
    }
}