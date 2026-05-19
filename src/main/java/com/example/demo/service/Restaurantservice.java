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

    // SAVE RESTAURANT
    public Restaurant save(Restaurant r) {
        return repo.save(r);
    }

    // GET ALL RESTAURANTS
    public List<Restaurant> getAll() {
        return repo.findAll();
    }

    // GET BY ID
    public Restaurant getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    // DELETE RESTAURANT
    public void delete(Long id) {
        repo.deleteById(id);
    }

    // UPDATE RESTAURANT
    public Restaurant update(Long id, Restaurant updated) {
        Restaurant r = getById(id);
        r.setName(updated.getName());
        r.setLocation(updated.getLocation());
        return repo.save(r);
    }
}