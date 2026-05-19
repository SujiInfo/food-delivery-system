package com.example.demo.service;

import com.example.demo.model.Restaurant;
import com.example.demo.repository.Restaurantrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Restaurantservice {

    @Autowired
    private Restaurantrepository repo;

    public Restaurant save(Restaurant r) {
        return repo.save(r);
    }

    public List<Restaurant> getAll() {
        return repo.findAll();
    }

    public Restaurant getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}